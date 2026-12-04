package com.tickets.ticketsBackend.exception;

public class InvalidCredentialsException extends RuntimeException {
    public InvalidCredentionalException(String message) {
        super(message);
    }
}
