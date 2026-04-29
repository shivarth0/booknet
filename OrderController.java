package com.booknet.controller;

import com.booknet.dto.OrderDto;
import com.booknet.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/orders")
public class OrderController {

    @Autowired private OrderService orderService;

    /**
     * POST /api/orders — place a new order
     */
    @PostMapping
    public ResponseEntity<OrderDto.Response> placeOrder(
            @Valid @RequestBody OrderDto.PlaceOrderRequest req,
            Authentication auth) {
        return ResponseEntity.ok(orderService.placeOrder(auth.getName(), req));
    }

    /**
     * GET /api/orders — get current user's orders
     */
    @GetMapping
    public ResponseEntity<Page<OrderDto.Response>> myOrders(
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "10") int size,
            Authentication auth) {
        return ResponseEntity.ok(orderService.getUserOrders(auth.getName(), page, size));
    }

    /**
     * GET /api/orders/{orderNumber}
     */
    @GetMapping("/{orderNumber}")
    public ResponseEntity<OrderDto.Response> getOrder(@PathVariable String orderNumber) {
        return ResponseEntity.ok(orderService.getOrderByNumber(orderNumber));
    }
}
