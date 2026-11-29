package br.edu.utfpr.pb.pw45s.server.dto;

import br.edu.utfpr.pb.pw45s.server.model.OrderStatus;
import br.edu.utfpr.pb.pw45s.server.model.StatusHistory;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class StatusHistoryDTO {

    private Long id;
    private OrderStatus previousStatus;
    private OrderStatus newStatus;
    private String note;
    private LocalDateTime changedAt;
    private String userName;

    public StatusHistoryDTO(StatusHistory history) {
        this.id = history.getId();
        this.previousStatus = history.getPreviousStatus();
        this.newStatus = history.getNewStatus();
        this.note = history.getNote();
        this.changedAt = history.getChangedAt();
        if (history.getUser() != null) {
            this.userName = history.getUser().getDisplayName();
        }
    }
}
