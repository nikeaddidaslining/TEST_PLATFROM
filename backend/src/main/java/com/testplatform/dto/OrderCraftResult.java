package com.testplatform.dto;

import lombok.Data;

@Data
public class OrderCraftResult {
    private String orderId;
    private String craftId;
    private String craftCode;
    private String message;
}
