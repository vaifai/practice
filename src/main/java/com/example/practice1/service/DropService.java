package com.example.practice1.service;

import com.example.practice1.component.DropComponent;
import com.example.practice1.dto.ClaimPassRequest;
import com.example.practice1.dto.ClaimPassResponse;
import com.example.practice1.dto.CreateDropRequest;
import com.example.practice1.dto.CreateDropResponse;
import com.example.practice1.models.Drop;
import com.example.practice1.models.Reservation;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class DropService {
    private static final Logger log = LoggerFactory.getLogger(DropService.class);
    private final DropComponent dropComponent;

    public CreateDropResponse createDrop(CreateDropRequest request) {
        log.info("Creating drop for creator: {}", request.getCreatorId());

        Drop drop = dropComponent.createDrop(
                request.getCreatorId(),
                Instant.now(),
                request.getTotalInventory()
        );

        return CreateDropResponse.builder()
                .dropId(drop.getDropId())
                .creatorId(drop.getCreatorId())
                .startTime(drop.getStartTime())
                .totalInventory(drop.getTotalInventory())
                .build();
    }

    public ClaimPassResponse claimPass(ClaimPassRequest request) {
        log.info("User {} claiming pass for drop: {}", request.getUserId(), request.getDropId());

        Reservation reservation = dropComponent.claimPass(request.getUserId(), request.getDropId());

        return ClaimPassResponse.builder()
                .reservationId(reservation.getReservationId())
                .dropId(reservation.getDropId())
                .userId(reservation.getUserId())
                .status(reservation.getStatus().name())
                .claimedAt(reservation.getClaimedAt())
                .build();
    }
}
