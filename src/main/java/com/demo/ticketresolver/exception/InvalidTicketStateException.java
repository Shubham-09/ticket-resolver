package com.demo.ticketresolver.exception;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.ResponseStatus;

// TODO: Add an annotation to automatically return a 409 CONFLICT HTTP status code
// Challenge: This tells Spring Boot what HTTP response to send when this exception is thrown.
@ResponseStatus(HttpStatus.CONFLICT)
public class InvalidTicketStateException extends RuntimeException {

    // TODO: Create a constructor that accepts a custom error message
    public InvalidTicketStateException(String message) {
        // TODO: Pass the message up to the parent RuntimeException class
        super(message);
    }
}


