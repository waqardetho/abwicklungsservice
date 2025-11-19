package de.kroschke.abwicklungsservice.api;

import de.kroschke.abwicklungsservice.dto.PaymentEventDto;
import de.kroschke.abwicklungsservice.dto.PrintEventDto;
import de.kroschke.abwicklungsservice.service.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/events")
public class EventController {
    private final OrderService orderService;

    public EventController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/payment")
    public ResponseEntity<Void> payment(@RequestBody PaymentEventDto event) {
        orderService.handlePaymentEvent(event);
        return ResponseEntity.ok().build();
    }

    @PostMapping("/print")
    public ResponseEntity<Void> print(@RequestBody PrintEventDto event) {
        orderService.handlePrintEvent(event);
        return ResponseEntity.ok().build();
    }
}
