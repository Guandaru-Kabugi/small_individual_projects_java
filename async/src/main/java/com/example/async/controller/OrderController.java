package com.example.async.controller;

import com.example.async.dto.Order;
import com.example.async.service.OrderFulfilmentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {

    private final OrderFulfilmentService orderFulfilmentService;

    @PostMapping
    public ResponseEntity<Order> createOrder(@RequestBody Order order) throws InterruptedException {
        orderFulfilmentService.processOrder(order);
        orderFulfilmentService.notifyUser(order);
        orderFulfilmentService.assignVendor(order);
        orderFulfilmentService.packaging(order);
        orderFulfilmentService.assignDelivery(order);
        orderFulfilmentService.assignTrailerAndDispatch(order);
        return ResponseEntity.ok(order);
    }
}
