package de.kroschke.abwicklungsservice.service;

import de.kroschke.abwicklungsservice.client.ShippingClient;
import de.kroschke.abwicklungsservice.domain.OrderProcess;
import de.kroschke.abwicklungsservice.domain.PaymentStatus;
import de.kroschke.abwicklungsservice.domain.PrintStatus;
import de.kroschke.abwicklungsservice.dto.*;
import org.springframework.stereotype.Service;

import java.util.Map;
import java.util.Optional;
import java.util.UUID;
import java.util.concurrent.ConcurrentHashMap;

@Service
public class OrderService {
    private final ShippingClient shippingClient;

    // Simple in-memory store instead of DB
    private final Map<String, OrderProcess> processes = new ConcurrentHashMap<>();

    public OrderService(ShippingClient shippingClient) {
        this.shippingClient = shippingClient;
    }

    // called by POST /api/orders – this represents the BestellEvent
    public OrderProcess createOrderAndReturnProcess(OrderRequestDto request) {
        String id = UUID.randomUUID().toString(); // order id

        OrderProcess process = new OrderProcess(
                id,
                request.licensePlate(),
                request.name()
        );

        processes.put(id, process);
        return process;
    }

    public void handlePaymentEvent(PaymentEventDto event) {
        OrderProcess process = processes.get(event.reference());
        if (process == null) {
            // in a real app: log / error handling
            return;
        }

        PaymentStatus status = "SUCCESS".equalsIgnoreCase(event.status())
                ? PaymentStatus.SUCCESS
                : PaymentStatus.FAILURE;

        process.setPaymentStatus(status);
        maybeTriggerShipment(process);
    }

    public void handlePrintEvent(PrintEventDto event) {
        OrderProcess process = processes.get(event.reference());
        if (process == null) {
            return;
        }

        process.setPrintStatus(PrintStatus.SUCCESS);
        // we ignore FAILURE here for minimal version
        maybeTriggerShipment(process);
    }

    // minimal shipment trigger logic for Task 1
    private void maybeTriggerShipment(OrderProcess process) {
        if (process.getPaymentStatus() == PaymentStatus.SUCCESS
                && process.getPrintStatus() == PrintStatus.SUCCESS) {

            ShipmentCreateRequest shipment = new ShipmentCreateRequest(
                    process.getId(), // parcelId – for demo
                    new ShipmentCreateRequest.Recipient(
                            process.getRecipientName(),
                            // pick it up from Order DB via other Http or request.
                            new ShipmentCreateRequest.Address(
                                    "Ladestr", "1", "22926", "Ahrensburg"
                            )
                    )
            );

            shippingClient.createShipment(shipment);
        }
    }

    public Optional<OrderProcess> getProcess(String id) {
        return Optional.ofNullable(processes.get(id));
    }
}
