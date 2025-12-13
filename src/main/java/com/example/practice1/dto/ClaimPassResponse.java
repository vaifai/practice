package com.example.practice1.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;

import java.time.Instant;

@Data
@Builder
@AllArgsConstructor
public class ClaimPassResponse {
    private String reservationId;
    private String dropId;
    private String userId;
    private String status;
    private Instant claimedAt;
}
