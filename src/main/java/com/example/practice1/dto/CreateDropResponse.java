package com.example.practice1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
public class CreateDropResponse {
    private String dropId;
    private String creatorId;
    private Instant startTime;
    private Integer totalInventory;
}
