package br.edu.utfpr.pb.pw45s.server.dto;

import br.edu.utfpr.pb.pw45s.server.model.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderDetailDTO {

    private Long id;
    private LocalDateTime orderDate;
    private OrderStatus status;
    private BigDecimal total;
    private String trackingCode;
    private CustomerDTO customer;
    private List<OrderItemDTO> items = new ArrayList<>();
    private List<DocumentDTO> documents = new ArrayList<>();
    private List<StatusHistoryDTO> history = new ArrayList<>();
    private List<OrderStatus> nextStatuses = new ArrayList<>();

    public OrderDetailDTO(Order order) {
        this.id = order.getId();
        this.orderDate = order.getOrderDate();
        this.status = order.getStatus();
        this.total = order.getTotal();
        this.trackingCode = order.getTrackingCode();
        this.customer = new CustomerDTO(order.getCustomer());
        for (OrderItem item : order.getItems()) {
            this.items.add(new OrderItemDTO(item));
        }
        for (Document document : order.getDocuments()) {
            this.documents.add(new DocumentDTO(document));
        }
        for (StatusHistory history : order.getHistory()) {
            this.history.add(new StatusHistoryDTO(history));
        }
        for (OrderStatus next : OrderStatus.values()) {
            if (order.getStatus().canChangeTo(next)) {
                this.nextStatuses.add(next);
            }
        }
    }
}
