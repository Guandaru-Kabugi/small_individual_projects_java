package com.example.async.service;

import com.example.async.dto.Order;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

@Slf4j
@Service
public class PaymentService {

    public void processPayment(Order order) throws InterruptedException {
        log.info("initiating payment for order {}", order.getProductId());

        Thread.sleep(2000L);
        log.info("payment for order completed {}", order.getProductId());
    }
}
