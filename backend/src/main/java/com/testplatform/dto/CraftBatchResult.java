package com.testplatform.dto;

import lombok.Data;

@Data
public class CraftBatchResult {
    private boolean success;
    private String message;
    private int count;
}
