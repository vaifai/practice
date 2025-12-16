package com.example.practice1.component;

import com.example.practice1.exceptions.DropNotFoundException;
import com.example.practice1.exceptions.DropNotStartedException;
import com.example.practice1.exceptions.DuplicateReservationException;
import com.example.practice1.exceptions.InventoryExhaustedException;
import com.example.practice1.models.Drop;
import com.example.practice1.models.Reservation;
import com.example.practice1.models.ReservationStatus;
import com.example.practice1.repository.DropRepository;
import com.example.practice1.repository.ReservationRepository;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.dao.DuplicateKeyException;
import org.springframework.dao.OptimisticLockingFailureException;
import org.springframework.stereotype.Component;

import java.time.Instant;
import java.util.UUID;

@Component
@RequiredArgsConstructor
public class DropComponent {
    private static final Logger log = LoggerFactory.getLogger(DropComponent.class);

    private final DropRepository dropRepository;
    private final ReservationRepository reservationRepository;
    private static final int MAX_RETRIES = 5;

    public Drop createDrop(String creatorId, Instant startTime, Integer totalInventory) {
        Drop drop = Drop.builder()
                .dropId(UUID.randomUUID().toString()) // required partition key
                .creatorId(creatorId) // required sort key
                .startTime(startTime)
                .totalInventory(totalInventory)
                .availableInventory(totalInventory) // start with full inventory
                .createdAt(Instant.now()) // audit info
                .build();

        dropRepository.save(drop);
        return drop;
    }

    public Reservation claimPass(String userId, String dropId) {
        // 1. Fetch drop
        Drop drop = dropRepository.findById(dropId)
                .orElseThrow(() -> new DropNotFoundException("Drop not found: " + dropId));

        // 2. Check if drop has started
        if (Instant.now().isBefore(drop.getStartTime())) {
            throw new DropNotStartedException("Drop has not started yet. Starts at: " + drop.getStartTime());
        }

        // 3. Check if user already has a reservation for this drop
        if (reservationRepository.findByUserIdAndDropId(userId, dropId).isPresent()) {
            throw new DuplicateReservationException("User already has a reservation for this drop");
        }

        // 4. Atomic inventory decrement with retry logic (optimistic locking)
        boolean inventoryDecremented = false;
        int attempt = 0;

        while (attempt < MAX_RETRIES && !inventoryDecremented) {
            attempt++;

            // Re-fetch drop for latest version
            Drop latestDrop = dropRepository.findById(dropId)
                    .orElseThrow(() -> new DropNotFoundException("Drop not found: " + dropId));

            if (latestDrop.getAvailableInventory() <= 0) {
                throw new InventoryExhaustedException("No inventory available for this drop");
            }

            latestDrop.setAvailableInventory(latestDrop.getAvailableInventory() - 1);

            try {
                dropRepository.save(latestDrop); // will fail if version has changed
                inventoryDecremented = true;
                log.info("Inventory decremented for drop {}: remaining={}",
                        dropId, latestDrop.getAvailableInventory());
            } catch (OptimisticLockingFailureException e) {
                log.warn("Optimistic locking conflict on drop {} (attempt {}), retrying...",
                        dropId, attempt);
                try {
                    Thread.sleep(10L * attempt); // simple backoff
                } catch (InterruptedException ie) {
                    Thread.currentThread().interrupt();
                    throw new RuntimeException("Interrupted during retry", ie);
                }
            }
        }

        if (!inventoryDecremented) {
            throw new InventoryExhaustedException("Failed to claim pass after " + MAX_RETRIES + " attempts");
        }

        // 5. Create reservation
        Reservation reservation = Reservation.builder()
                .userId(userId)
                .dropId(dropId)
                .creatorId(drop.getCreatorId())
                .status(ReservationStatus.PENDING)
                .claimedAt(Instant.now())
                .build();

        try {
            Reservation saved = reservationRepository.save(reservation);
            log.info("Created reservation: {}", saved);
            return saved;
        } catch (DuplicateKeyException e) {
            // This should not happen due to check in step 3, but handle it gracefully
            throw new DuplicateReservationException("Race condition: User already has a reservation");
        }
    }
}
