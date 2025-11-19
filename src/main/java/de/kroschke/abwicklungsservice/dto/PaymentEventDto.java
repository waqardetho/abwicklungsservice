package de.kroschke.abwicklungsservice.dto;

public record PaymentEventDto(
        String reference,   // order id
        String status       // "SUCCESS" or "FAILURE"
) {}
