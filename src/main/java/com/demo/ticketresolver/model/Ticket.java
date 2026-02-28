package com.demo.ticketresolver.model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDateTime;

// TODO: Mark this class as a JPA Entity
@Entity
@Getter
@Setter
public class Ticket {

    // TODO: Define the Primary Key 'id'
    @Id
    // TODO: Configure it to Auto-Increment (IDENTITY strategy)
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String title;
    private String description;
    private String employeeName;

    // TODO: Map this Enum to the database as a String (not as an Integer)
    @Enumerated(EnumType.STRING)
    private TicketStatus status;

    private LocalDateTime createdAt;

    // CONSTRUCTORS:

    // TODO: Write the Default Constructor (Required by JPA)
    // Challenge: Set the default values when a ticket is first created.
    // 1. Set 'createdAt' to the current time.
    // 2. Set 'status' of a new ticket to 'OPEN' by default.
    public Ticket() {
        this.createdAt = LocalDateTime.now();
        this.status = TicketStatus.OPEN;
    }

    // TODO: Write the parameterized Constructor (to set title, description, and employeeName)
    // Also set 'createdAt' to the current time and 'status' to 'OPEN' in this constructor as well.
    public Ticket(String title, String description, String employeeName) {
        this.title = title;
        this.description = description;
        this.employeeName = employeeName;
        this.createdAt = LocalDateTime.now();
        this.status = TicketStatus.OPEN;
    }

    // TODO: Write the Getters and Setters for all fields
    // You have 2 options:
    // 1. Manually write them
    // 2. Use the lombok library to auto-generate them
    // ✅ Getters and Setters
}