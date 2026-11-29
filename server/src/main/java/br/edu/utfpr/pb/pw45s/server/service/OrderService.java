package br.edu.utfpr.pb.pw45s.server.service;

import br.edu.utfpr.pb.pw45s.server.dto.DocumentDTO;
import br.edu.utfpr.pb.pw45s.server.dto.OrderDetailDTO;
import br.edu.utfpr.pb.pw45s.server.dto.OrderListDTO;
import br.edu.utfpr.pb.pw45s.server.dto.StatusChangeDTO;
import br.edu.utfpr.pb.pw45s.server.error.BusinessException;
import br.edu.utfpr.pb.pw45s.server.error.NotFoundException;
import br.edu.utfpr.pb.pw45s.server.model.*;
import br.edu.utfpr.pb.pw45s.server.repository.DocumentRepository;
import br.edu.utfpr.pb.pw45s.server.repository.OrderRepository;
import br.edu.utfpr.pb.pw45s.server.repository.OrderSpecification;
import br.edu.utfpr.pb.pw45s.server.repository.StatusHistoryRepository;
import br.edu.utfpr.pb.pw45s.server.repository.UserRepository;
import br.edu.utfpr.pb.pw45s.server.storage.payload.FileResponse;
import br.edu.utfpr.pb.pw45s.server.storage.service.StorageService;
import cn.hutool.core.io.FileTypeUtil;
import jakarta.servlet.http.HttpServletResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.io.InputStream;
import java.net.URLEncoder;
import java.nio.charset.StandardCharsets;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Service
@Slf4j
public class OrderService {

    public static final String BUCKET = "documentos";
    private static final long MAX_FILE_SIZE = 5 * 1024 * 1024;

    private final OrderRepository orderRepository;
    private final DocumentRepository documentRepository;
    private final StatusHistoryRepository statusHistoryRepository;
    private final UserRepository userRepository;
    private final StorageService storageService;
    private final EmailService emailService;

    public OrderService(OrderRepository orderRepository,
                        DocumentRepository documentRepository,
                        StatusHistoryRepository statusHistoryRepository,
                        UserRepository userRepository,
                        StorageService storageService,
                        EmailService emailService) {
        this.orderRepository = orderRepository;
        this.documentRepository = documentRepository;
        this.statusHistoryRepository = statusHistoryRepository;
        this.userRepository = userRepository;
        this.storageService = storageService;
        this.emailService = emailService;
    }

    @Transactional(readOnly = true)
    public Page<OrderListDTO> findAll(OrderStatus status, String customer,
                                      LocalDate start, LocalDate end, Pageable pageable) {
        return orderRepository.findAll(OrderSpecification.filter(status, customer, start, end), pageable)
                .map(OrderListDTO::new);
    }

    @Transactional(readOnly = true)
    public OrderDetailDTO findById(Long id) {
        return new OrderDetailDTO(getOrder(id));
    }

    @Transactional
    public OrderDetailDTO changeStatus(Long id, StatusChangeDTO dto, String username) {
        Order order = getOrder(id);
        OrderStatus previous = order.getStatus();
        OrderStatus next = dto.getStatus();

        if (!previous.canChangeTo(next)) {
            throw new BusinessException("Não é possível alterar o pedido de "
                    + previous.getDescription() + " para " + next.getDescription() + ".");
        }

        Document invoice = null;
        if (next == OrderStatus.EM_TRANSPORTE) {
            invoice = documentRepository.findFirstByOrderIdAndTypeOrderByUploadDateDesc(id, DocumentType.NOTA_FISCAL);
            if (invoice == null) {
                throw new BusinessException("Anexe a nota fiscal (PDF) antes de enviar o pedido para transporte.");
            }
        }

        if (dto.getTrackingCode() != null && !dto.getTrackingCode().isBlank()) {
            order.setTrackingCode(dto.getTrackingCode());
        }
        order.setStatus(next);
        orderRepository.save(order);

        StatusHistory history = new StatusHistory();
        history.setOrder(order);
        history.setPreviousStatus(previous);
        history.setNewStatus(next);
        history.setNote(dto.getNote());
        history.setChangedAt(LocalDateTime.now());
        history.setUser(userRepository.findUserByUsername(username));
        statusHistoryRepository.save(history);

        log.info("Pedido {} alterado de {} para {} por {}", id, previous, next, username);

        emailService.sendStatusChange(order, invoice);
        return new OrderDetailDTO(order);
    }

    @Transactional
    public DocumentDTO uploadDocument(Long orderId, MultipartFile file, DocumentType type, String username) {
        Order order = getOrder(orderId);

        if (file == null || file.isEmpty()) {
            throw new BusinessException("Selecione um arquivo.");
        }
        if (file.getSize() > MAX_FILE_SIZE) {
            throw new BusinessException("O arquivo excede o tamanho máximo permitido (5MB).");
        }
        String contentType = getContentType(file);
        if (contentType == null) {
            throw new BusinessException("Tipo de arquivo não permitido. Envie PDF, PNG ou JPG.");
        }
        if (type == DocumentType.NOTA_FISCAL && !contentType.equals("application/pdf")) {
            throw new BusinessException("A nota fiscal deve ser um arquivo PDF.");
        }

        FileResponse fileResponse = storageService.putObject(file, BUCKET, contentType);
        if (fileResponse == null) {
            throw new BusinessException("Não foi possível salvar o arquivo.");
        }

        Document document = new Document();
        document.setOrder(order);
        document.setType(type);
        document.setFileName(fileResponse.getFilename());
        document.setOriginalName(file.getOriginalFilename());
        document.setContentType(contentType);
        document.setUploadDate(LocalDateTime.now());
        document.setUser(userRepository.findUserByUsername(username));
        documentRepository.save(document);

        log.info("Documento {} ({}) anexado ao pedido {} por {}",
                document.getOriginalName(), type, orderId, username);
        return new DocumentDTO(document);
    }

    @Transactional(readOnly = true)
    public void downloadDocument(Long documentId, HttpServletResponse response) {
        Document document = documentRepository.findById(documentId)
                .orElseThrow(() -> new NotFoundException("Documento não encontrado."));
        try (InputStream in = storageService.downloadObject(BUCKET, document.getFileName())) {
            if (in == null) {
                throw new NotFoundException("Arquivo não encontrado no armazenamento.");
            }
            response.setContentType(document.getContentType());
            response.setHeader("Content-Disposition", "inline;filename="
                    + URLEncoder.encode(document.getOriginalName(), StandardCharsets.UTF_8));
            in.transferTo(response.getOutputStream());
        } catch (IOException e) {
            log.error("Erro ao baixar o documento {}: {}", documentId, e.getMessage());
        }
    }

    private Order getOrder(Long id) {
        return orderRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Pedido não encontrado."));
    }

    private String getContentType(MultipartFile file) {
        try (InputStream in = file.getInputStream()) {
            String type = FileTypeUtil.getType(in);
            if ("pdf".equalsIgnoreCase(type)) {
                return "application/pdf";
            }
            if ("png".equalsIgnoreCase(type)) {
                return "image/png";
            }
            if ("jpg".equalsIgnoreCase(type) || "jpeg".equalsIgnoreCase(type)) {
                return "image/jpeg";
            }
        } catch (IOException e) {
            log.error("Erro ao ler o arquivo enviado: {}", e.getMessage());
        }
        return null;
    }
}
