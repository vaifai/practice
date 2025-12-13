package com.example.practice1.repository;

import com.example.practice1.models.Reservation;
import lombok.RequiredArgsConstructor;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class ReservationRepository {
    private static final Logger log = LoggerFactory.getLogger(ReservationRepository.class);
    private final DynamoDbTable<Reservation> reservationTable;

    public Reservation save(Reservation reservation) {
        reservationTable.putItem(reservation);
        log.info("Saved reservation: {}", reservation);
        return reservation;
    }

    public Optional<Reservation> findByUserAndDrop(String userId, String dropId) {
        Reservation reservation = reservationTable.getItem(r -> r.key(k -> k.partitionValue(userId).sortValue(dropId)));
        return Optional.ofNullable(reservation);
    }
}
