package org.example.jubjubapi.ticket.infra;

import org.example.jubjubapi.seat.entity.Seat;
import org.example.jubjubapi.ticket.domain.Ticket;
import org.example.jubjubapi.ticket.domain.TicketStatus;
import org.springframework.stereotype.Component;

import java.math.BigDecimal;

@Component
public class TicketMappers {
    public TicketJpaEntity toEntity(Ticket domain) {
        return new TicketJpaEntity(domain.getExternalTicketId(),domain.getPerformanceId(),domain.getSeat(),domain.getPrice(),domain.getStatus());
    }

    public Ticket toDomain(TicketJpaEntity entity) {
        return new Ticket(entity.getExternalTicketId(),entity.getPerformanceId(),entity.getSeat(),entity.getPrice(),entity.getStatus());
    }
}
