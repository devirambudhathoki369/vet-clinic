package com.vetclinic.vet_clinic.exception;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class ApiExceptionHandlerTest {

    private final ApiExceptionHandler handler = new ApiExceptionHandler();

    @Test
    void returnsTheNotFoundMessage() {
        assertEquals("Owner not found", handler.notFound(new NotFoundException("Owner not found")).get("error"));
    }

    @Test
    void returnsTheBadRequestMessage() {
        assertEquals("Invalid owner", handler.badRequest(new BadRequestException("Invalid owner")).get("error"));
    }

    @Test
    void returnsTheConflictMessage() {
        assertEquals("Time is already booked", handler.conflict(new ConflictException("Time is already booked")).get("error"));
    }

    @Test
    void returnsTheInvalidValueMessage() {
        assertEquals("Owner name cannot be empty",
                handler.invalidValue(new IllegalArgumentException("Owner name cannot be empty")).get("error"));
    }
}
