package br.edu.utfpr.pb.pw45s.server.service;

import br.edu.utfpr.pb.pw45s.server.model.Document;
import br.edu.utfpr.pb.pw45s.server.model.Order;
import br.edu.utfpr.pb.pw45s.server.model.User;
import br.edu.utfpr.pb.pw45s.server.storage.service.StorageService;
import jakarta.mail.internet.MimeMessage;
import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.mail.javamail.MimeMessageHelper;
import org.springframework.stereotype.Service;

import java.io.InputStream;
import java.time.format.DateTimeFormatter;

@Service
@Slf4j
public class EmailService {

    private final JavaMailSender mailSender;
    private final StorageService storageService;
    private final String from;

    public EmailService(JavaMailSender mailSender, StorageService storageService,
                        @Value("${app.mail.from}") String from) {
        this.mailSender = mailSender;
        this.storageService = storageService;
        this.from = from;
    }

    public void sendStatusChange(Order order, Document invoice) {
        String to = order.getCustomer().getEmail();
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, true, "UTF-8");
            helper.setFrom(from);
            helper.setTo(to);
            helper.setSubject("Pedido #" + order.getId() + " - " + order.getStatus().getDescription());
            helper.setText(buildBody(order), true);

            if (invoice != null) {
                try (InputStream in = storageService.downloadObject(OrderService.BUCKET, invoice.getFileName())) {
                    if (in != null) {
                        helper.addAttachment(invoice.getOriginalName(),
                                new ByteArrayResource(in.readAllBytes()), invoice.getContentType());
                    }
                }
            }

            mailSender.send(message);
            log.info("E-mail enviado para {} sobre o pedido {} (status {})",
                    to, order.getId(), order.getStatus());
        } catch (Exception e) {
            log.error("Erro ao enviar e-mail para {} sobre o pedido {}: {}",
                    to, order.getId(), e.getMessage());
        }
    }

    public void sendAccountActivated(User user, String perfil) {
        if (user.getEmail() == null || user.getEmail().isBlank()) {
            return;
        }
        try {
            MimeMessage message = mailSender.createMimeMessage();
            MimeMessageHelper helper = new MimeMessageHelper(message, "UTF-8");
            helper.setFrom(from);
            helper.setTo(user.getEmail());
            helper.setSubject("Sua conta foi ativada");
            helper.setText("<h2>Olá, " + user.getDisplayName() + "!</h2>"
                    + "<p>Sua conta no painel administrativo foi ativada com o perfil <b>" + perfil + "</b>.</p>"
                    + "<p>Você já pode acessar o sistema com o usuário <b>" + user.getUsername() + "</b>.</p>", true);
            mailSender.send(message);
            log.info("E-mail de ativação enviado para {} ({})", user.getUsername(), user.getEmail());
        } catch (Exception e) {
            log.error("Erro ao enviar e-mail de ativação para {}: {}", user.getUsername(), e.getMessage());
        }
    }

    private String buildBody(Order order) {
        String trackingCode = "";
        if (order.getTrackingCode() != null && !order.getTrackingCode().isBlank()) {
            trackingCode = "<p>Código de rastreio: <b>" + order.getTrackingCode() + "</b></p>";
        }
        return "<h2>Olá, " + order.getCustomer().getName() + "!</h2>"
                + "<p>O seu pedido <b>#" + order.getId() + "</b>, realizado em "
                + order.getOrderDate().format(DateTimeFormatter.ofPattern("dd/MM/yyyy"))
                + ", foi atualizado.</p>"
                + "<p>Nova situação: <b>" + order.getStatus().getDescription() + "</b></p>"
                + trackingCode
                + "<p>Obrigado por comprar com a gente!</p>";
    }
}
