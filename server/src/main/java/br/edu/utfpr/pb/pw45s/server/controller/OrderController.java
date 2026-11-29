package br.edu.utfpr.pb.pw45s.server.controller;

import br.edu.utfpr.pb.pw45s.server.dto.DocumentDTO;
import br.edu.utfpr.pb.pw45s.server.dto.OrderDetailDTO;
import br.edu.utfpr.pb.pw45s.server.dto.OrderListDTO;
import br.edu.utfpr.pb.pw45s.server.dto.StatusChangeDTO;
import br.edu.utfpr.pb.pw45s.server.model.DocumentType;
import br.edu.utfpr.pb.pw45s.server.model.OrderStatus;
import br.edu.utfpr.pb.pw45s.server.service.OrderService;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.validation.Valid;
import org.springdoc.core.annotations.ParameterObject;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.web.PageableDefault;
import org.springframework.data.web.PagedModel;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.security.Principal;
import java.time.LocalDate;

@RestController
@RequestMapping("orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @GetMapping
    public ResponseEntity<PagedModel<OrderListDTO>> findAll(
            @RequestParam(required = false) OrderStatus status,
            @RequestParam(required = false) String customer,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate start,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE) LocalDate end,
            @ParameterObject @PageableDefault(size = 10, sort = "orderDate", direction = Sort.Direction.DESC) Pageable pageable) {
        return ResponseEntity.ok(new PagedModel<>(orderService.findAll(status, customer, start, end, pageable)));
    }

    @GetMapping("{id}")
    public ResponseEntity<OrderDetailDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(orderService.findById(id));
    }

    @PutMapping("{id}/status")
    public ResponseEntity<OrderDetailDTO> changeStatus(@PathVariable Long id,
                                                       @RequestBody @Valid StatusChangeDTO dto,
                                                       Principal principal) {
        return ResponseEntity.ok(orderService.changeStatus(id, dto, principal.getName()));
    }

    @PostMapping(value = "{id}/documents", consumes = MediaType.MULTIPART_FORM_DATA_VALUE)
    public ResponseEntity<DocumentDTO> uploadDocument(@PathVariable Long id,
                                                      @RequestParam("file") MultipartFile file,
                                                      @RequestParam("type") DocumentType type,
                                                      Principal principal) {
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(orderService.uploadDocument(id, file, type, principal.getName()));
    }

    @GetMapping("documents/{documentId}")
    public void downloadDocument(@PathVariable Long documentId, HttpServletResponse response) {
        orderService.downloadDocument(documentId, response);
    }
}
