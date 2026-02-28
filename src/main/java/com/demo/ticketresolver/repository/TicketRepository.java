package com.demo.ticketresolver.repository;

import com.demo.ticketresolver.model.Ticket;
import com.demo.ticketresolver.model.TicketStatus;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import java.util.List;
import java.util.Optional;

// TODO: Mark this interface as a Spring Data Repository component
@Repository
// TODO: Extend the correct interface to get standard CRUD operations
// Hint: Pass in the Entity class and the data type of its Primary Key
public interface TicketRepository extends JpaRepository<Ticket, Long> {

    // Derived query method to fetch ALL tickets
    // Order the results by the 'createdAt' field in Descending order (newest first)
    List<Ticket> findAllByOrderByCreatedAtDesc();

    // TODO: Write a derived query method to fetch tickets matching a specific 'status'
    // Challenge: Order the results by the 'createdAt' field in Descending order (newest first)
    List<Ticket> findByStatusOrderByCreatedAtDesc(TicketStatus status);

//    @Override
//    Optional<Ticket> findById(Long id);
//
//    @Override
//    Ticket save(Ticket entity);
}



