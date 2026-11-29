package br.edu.utfpr.pb.pw45s.server.dto;

import br.edu.utfpr.pb.pw45s.server.model.Order;
import br.edu.utfpr.pb.pw45s.server.model.OrderStatus;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class OrderListDTO {

    private Long id;
    private LocalDateTime orderDate;
    private OrderStatus status;
    private BigDecimal total;
    private String customerName;
    private String trackingCode;

    public OrderListDTO(Order order) {
        this.id = order.getId();
        this.orderDate = order.getOrderDate();
        this.status = order.getStatus();
        this.total = order.getTotal();
        this.customerName = order.getCustomer().getName();
        this.trackingCode = order.getTrackingCode();
    }
}
