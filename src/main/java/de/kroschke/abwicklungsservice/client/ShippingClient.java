package de.kroschke.abwicklungsservice.client;

import de.kroschke.abwicklungsservice.dto.ShipmentCreateRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.PostMapping;

@FeignClient(
        name = "shippingClient",
        url = "${shipping-service.url}"
)
public interface ShippingClient {
    @PostMapping("/shipments")
    void createShipment(ShipmentCreateRequest request);
}
