package de.kroschke.abwicklungsservice.api;

import de.kroschke.abwicklungsservice.domain.OrderProcess;
import de.kroschke.abwicklungsservice.dto.OrderRequestDto;
import de.kroschke.abwicklungsservice.service.OrderService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/orders")
public class OrderController {
    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<Map<String, String>> createOrder(@RequestBody OrderRequestDto request) {
        OrderProcess process = orderService.createOrderAndReturnProcess(request);
        return ResponseEntity.ok(Map.of("id", process.getId()));
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderProcess> getStatus(@PathVariable String id) {
        return ResponseEntity.of(orderService.getProcess(id));
    }
}
