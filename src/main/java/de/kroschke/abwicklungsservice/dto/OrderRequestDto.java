package de.kroschke.abwicklungsservice.dto;


public record OrderRequestDto(
        String licensePlate,
        String name,
        String street,
        String houseNumber,
        String zipCode,
        String city
) {}
