package br.edu.utfpr.pb.pw45s.server.repository;

import br.edu.utfpr.pb.pw45s.server.model.Order;
import br.edu.utfpr.pb.pw45s.server.model.OrderStatus;
import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

public class OrderSpecification {

    public static Specification<Order> filter(OrderStatus status, String customer, LocalDate start, LocalDate end) {
        return (root, query, cb) -> {
            List<Predicate> predicates = new ArrayList<>();
            if (status != null) {
                predicates.add(cb.equal(root.get("status"), status));
            }
            if (customer != null && !customer.isBlank()) {
                predicates.add(cb.like(cb.lower(root.get("customer").<String>get("name")),
                        "%" + customer.toLowerCase() + "%"));
            }
            if (start != null) {
                predicates.add(cb.greaterThanOrEqualTo(root.<LocalDateTime>get("orderDate"), start.atStartOfDay()));
            }
            if (end != null) {
                predicates.add(cb.lessThan(root.<LocalDateTime>get("orderDate"), end.plusDays(1).atStartOfDay()));
            }
            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
