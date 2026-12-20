package org.example.jubjubapi.ticket.domain;


import jakarta.persistence.*;
import lombok.Builder;
import lombok.Getter;
import org.example.jubjubapi.global.entity.BaseEntity;
import org.example.jubjubapi.seat.entity.Seat;
import org.example.jubjubapi.ticket.exception.TicketErrorCode;
import org.example.jubjubapi.ticket.exception.TicketException;

import java.math.BigDecimal;
import java.time.LocalDateTime;
import java.util.Objects;


@Getter
public class Ticket extends BaseEntity {

    private Long id;
    private Seat seat;
    private Long externalTicketId;//원본 티켓 서버의 ID.
    private Long performanceId;
    private TicketStatus status;
    private BigDecimal price;

    @Builder
    public Ticket(Long externalTicketId, Long performanceId, Seat seat, BigDecimal price, TicketStatus status) {
        this.externalTicketId = Objects.requireNonNull(externalTicketId, "외부 티켓 ID는 필수입니다.");
        this.performanceId = Objects.requireNonNull(performanceId, "회차 ID는 필수입니다.");
        this.seat = seat;
        if (price == null || price.signum() < 0) {
            throw new TicketException(TicketErrorCode.INVALID_TICKET_PRICE);
        }
        this.price = price;
        // 이미 판매된 티켓도 동기화하므로 AVAILABLE을 기본값으로 삼지 않는다.
        this.status = Objects.requireNonNull(status, "티켓 상태는 필수입니다.");
    }

    public void update(TicketStatus status, BigDecimal price) {
        this.status = status;
        this.price = price;
    }

    // 호출하는 이벤트 처리 서비스가 중복·순서 검증을 먼저 수행해야 한다.
    public void updateStatus(TicketStatus status) {
        this.status = Objects.requireNonNull(status, "티켓 상태는 필수입니다.");
    }

    }


