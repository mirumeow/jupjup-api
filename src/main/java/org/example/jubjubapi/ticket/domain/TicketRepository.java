package org.example.jubjubapi.ticket.domain;


import org.springframework.data.domain.Pageable;

import java.util.List;
import java.util.Optional;

public interface TicketRepository {
    Optional<Ticket> findByExternalTicketId(Long externalTicketId);


    List<Ticket> search(Long performanceId,
                        TicketStatus status, Pageable pageable);

    // 구독 생성/재활성화와 티켓 삭제가 같은 티켓에 대해 동시에 진행되지 않게 한다.
    Optional<Ticket> findByIdForUpdate(Long ticketId);

    // 예약 기능 구현이 아니라 티켓 삭제 전 참조 확인만 수행한다.
    long countReservationReferences(Long ticketId);

    // 기존 Reservation은 ticketId 숫자만 보관한다. DB FK가 없으면 동시 예약을
    // 사전 조회만으로 보호할 수 없으므로 물리 삭제를 허용하지 않는다. MySQL 8 기준.
    long countRestrictiveReservationForeignKeys();
}
