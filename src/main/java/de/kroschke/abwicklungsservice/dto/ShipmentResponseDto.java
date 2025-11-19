package de.kroschke.abwicklungsservice.dto;

public record ShipmentResponseDto(String name,
                                  String street,
                                  String houseNumber,
                                  String zipCode,
                                  String city
) {
}
