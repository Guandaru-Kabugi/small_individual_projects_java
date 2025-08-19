package com.example.async.service;

import com.example.async.dto.Order;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.scheduling.annotation.Async;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
@Slf4j
@RequiredArgsConstructor
public class OrderFulfilmentService {

    private final InventoryService inventoryService;
    private final PaymentService paymentService;

    public void processOrder(Order order) throws InterruptedException {

        order.setTrackingId(UUID.randomUUID().toString());
        if(inventoryService.checkProductAvailability(order.getProductId())){
            paymentService.processPayment(order);
        }else{
            throw new RuntimeException("Product not available for this order");
        }
    }

    //async
    @Async("async-task-executor")
    public void notifyUser (Order order) throws InterruptedException {

        Thread.sleep(4000L);
        log.info("notifying user for order: {} {}",order.getProductId(), Thread.currentThread().getName());
    }
    @Async("async-task-executor")
    public void assignVendor(Order order) throws InterruptedException{
        Thread.sleep(5000L);
        log.info("assigning vendor for order: {} Thread Name: {}", order.getProductId(), Thread.currentThread().getName());
    }
    @Async("async-task-executor")
    public void packaging(Order order) throws InterruptedException {
        Thread.sleep(2000L);
        log.info("packaging for order: {} Thread Name: {}",order.getProductId(), Thread.currentThread().getName());
    }
    @Async("async-task-executor")
    public void assignDelivery(Order order) throws InterruptedException{
        Thread.sleep(5000L);
        log.info("assigning delivery for order: {} Thread Name: {}",order.getProductId(), Thread.currentThread().getName());
    }
    @Async("async-task-executor")
    public void assignTrailerAndDispatch(Order order) throws InterruptedException {
        Thread.sleep(3000L);
        log.info("Dispatched for order: {} Thread Name: {}", order.getProductId(), Thread.currentThread().getName());
    }
}
