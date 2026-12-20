package org.example.jubjubapi.ticket.domain.dto;

import lombok.Getter;
import org.example.jubjubapi.ticket.domain.Ticket;
import org.example.jubjubapi.ticket.domain.TicketStatus;

import java.math.BigDecimal;
import java.time.LocalDateTime;

@Getter
public class TicketResult {
    private final Long id;
    private final Long externalTicketId;
    private final BigDecimal price;
    private final TicketStatus status;
    private final LocalDateTime createdAt;
    private final LocalDateTime updatedAt;

    public TicketResult(Long id, Long externalTicketId, BigDecimal price, TicketStatus status,
                        LocalDateTime createdAt, LocalDateTime updatedAt) {
        this.id = id;
        this.externalTicketId = externalTicketId;
        this.price = price;
        this.status = status;
        this.createdAt = createdAt;
        this.updatedAt = updatedAt;
    }

    public static TicketResult from(Ticket ticket) {
        return new TicketResult(ticket.getId(), ticket.getExternalTicketId(), ticket.getPrice(),
                ticket.getStatus(), ticket.getCreatedAt(), ticket.getUpdatedAt());
    }
}
