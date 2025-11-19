package de.kroschke.abwicklungsservice.dto;

public record ShipmentCreateRequest(
        String parcelId,
        Recipient recipient
) {
    public record Recipient(
            String name,
            Address address
    ) {}

    public record Address(
            String street,
            String houseNumber,
            String zipCode,
            String city
    ) {}
}
