package com.example.async.dto;

import lombok.Data;

@Data
public class Order {

    private String orderId;
    private String productId;
    private String name;
    private String trackingId;
    private String date;
}
