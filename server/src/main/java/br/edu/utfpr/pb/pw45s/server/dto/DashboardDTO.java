package br.edu.utfpr.pb.pw45s.server.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class DashboardDTO {

    private long totalOrders;
    private Map<String, Long> ordersByStatus;
    private List<MonthlySalesDTO> monthlySales;
    private BigDecimal totalSales;
}
