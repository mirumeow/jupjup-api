package org.example.jubjubapi.ticket.infra;

import org.example.jubjubapi.ticket.domain.Ticket;
import org.example.jubjubapi.ticket.domain.TicketRepository;
import org.example.jubjubapi.ticket.domain.TicketStatus;
import org.example.jubjubapi.ticketserver.client.TicketServerClient;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class TicketRepositoryImpl implements TicketRepository {

    private final SpringDataTicketRepsitory jpaRepository;
    private final TicketMappers mapper;
    public TicketRepositoryImpl(SpringDataTicketRepsitory jpaRepository,TicketMappers mapper) {
        this.jpaRepository = jpaRepository;
        this.mapper = new TicketMappers();
    }


    @Override
    public Optional<Ticket> findByExternalTicketId(Long externalTicketId) {
        return Optional.empty();
    }

    @Override
    public List<Ticket> search(Long performanceId, TicketStatus status, Pageable pageable) {
        return List.of();
    }

    @Override
    public Optional<Ticket> findByIdForUpdate(Long ticketId) {
        return Optional.empty();
    }

    @Override
    public long countReservationReferences(Long ticketId) {
        return 0;
    }

    @Override
    public long countRestrictiveReservationForeignKeys() {
        return 0;
    }
}
