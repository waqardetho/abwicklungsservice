package de.kroschke.abwicklungsservice.dto;

public record PrintEventDto(
        String id,          // print job id (not used much here)
        String reference,   // order id
        String licensePlate
) {}
