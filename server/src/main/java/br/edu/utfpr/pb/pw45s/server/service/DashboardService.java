package br.edu.utfpr.pb.pw45s.server.service;

import br.edu.utfpr.pb.pw45s.server.dto.DashboardDTO;
import br.edu.utfpr.pb.pw45s.server.dto.MonthlySalesDTO;
import br.edu.utfpr.pb.pw45s.server.model.Order;
import br.edu.utfpr.pb.pw45s.server.model.OrderStatus;
import br.edu.utfpr.pb.pw45s.server.repository.OrderRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.math.BigDecimal;
import java.time.YearMonth;
import java.util.ArrayList;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

@Service
public class DashboardService {

    private final OrderRepository orderRepository;

    public DashboardService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    @Transactional(readOnly = true)
    public DashboardDTO getDashboard() {
        Map<String, Long> ordersByStatus = new LinkedHashMap<>();
        long totalOrders = 0;
        for (OrderStatus status : OrderStatus.values()) {
            long count = orderRepository.countByStatus(status);
            ordersByStatus.put(status.name(), count);
            totalOrders += count;
        }

        YearMonth firstMonth = YearMonth.now().minusMonths(11);
        Map<YearMonth, BigDecimal> sales = new LinkedHashMap<>();
        for (int i = 0; i < 12; i++) {
            sales.put(firstMonth.plusMonths(i), BigDecimal.ZERO);
        }

        List<Order> orders = orderRepository.findByOrderDateGreaterThanEqualAndStatusNot(
                firstMonth.atDay(1).atStartOfDay(), OrderStatus.CANCELADO);
        BigDecimal totalSales = BigDecimal.ZERO;
        for (Order order : orders) {
            YearMonth month = YearMonth.from(order.getOrderDate());
            if (sales.containsKey(month)) {
                sales.put(month, sales.get(month).add(order.getTotal()));
                totalSales = totalSales.add(order.getTotal());
            }
        }

        List<MonthlySalesDTO> monthlySales = new ArrayList<>();
        for (Map.Entry<YearMonth, BigDecimal> entry : sales.entrySet()) {
            monthlySales.add(new MonthlySalesDTO(entry.getKey().toString(), entry.getValue()));
        }

        return new DashboardDTO(totalOrders, ordersByStatus, monthlySales, totalSales);
    }
}
