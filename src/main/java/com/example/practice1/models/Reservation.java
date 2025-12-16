package com.example.practice1.models;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "reservations")
@CompoundIndex(name = "user_drop_unique", def = "{'userId': 1, 'dropId': 1}", unique = true)
public class Reservation {
    @Id
    private String reservationId;    // UUID

    private String dropId;
    private String creatorId;
    private String userId;
    private ReservationStatus status;
    private Instant claimedAt;
    private Instant expiresAt;
}
