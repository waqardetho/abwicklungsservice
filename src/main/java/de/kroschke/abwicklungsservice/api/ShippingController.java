package de.kroschke.abwicklungsservice.api;

import de.kroschke.abwicklungsservice.dto.ShipmentCreateRequest;
import de.kroschke.abwicklungsservice.dto.ShipmentResponseDto;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class ShippingController {
    private static final Logger log = LoggerFactory.getLogger(ShippingController.class);

    @PostMapping("/shipments")
    public ResponseEntity<ShipmentResponseDto> createShipment(@RequestBody ShipmentCreateRequest request) {
        log.info("Received shipment request: {}");
        var recipient = request.recipient();
        var addr = recipient.address();

        ShipmentResponseDto response = new ShipmentResponseDto(
                recipient.name(),
                addr.street(),
                addr.houseNumber(),
                addr.zipCode(),
                addr.city()
        );

        return ResponseEntity.ok(response);
    }
}
