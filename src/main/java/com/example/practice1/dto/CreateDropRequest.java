package com.example.practice1.dto;

import lombok.Data;

import java.time.Instant;

@Data
public class CreateDropRequest {
    private String creatorId;
    private Instant startTime;
    private Integer totalInventory;
}
