package com.example.practice1.repository;

import com.example.practice1.models.Drop;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Repository;
import software.amazon.awssdk.enhanced.dynamodb.DynamoDbTable;
import software.amazon.awssdk.services.dynamodb.DynamoDbClient;
import software.amazon.awssdk.services.dynamodb.model.AttributeValue;

import java.util.Optional;


@Repository
@RequiredArgsConstructor
public class DropRepository {
    private final DynamoDbTable<Drop> dropTable;
    private static final Logger log = LoggerFactory.getLogger(DropRepository.class);

    public void save(Drop drop) {
        dropTable.putItem(drop);
        log.info("Drop saved successfully : {}", drop);
    }

    public Optional<Drop> findByDropId(String dropId) {
        Drop drop = dropTable.getItem(r -> r.key(k -> k.partitionValue(dropId)));
        return Optional.ofNullable(drop);
    }

    public boolean decrementInventory(String dropId, Long expectedVersion) {
        Drop drop = findByDropId(dropId).orElseThrow(() -> new IllegalArgumentException("Drop not found"));

        if (drop.getAvailableInventory() > 0 && drop.getVersion().equals(expectedVersion)) {
            drop.setAvailableInventory(drop.getAvailableInventory() - 1);
            drop.setVersion(drop.getVersion() + 1);
            dropTable.putItem(drop); // Save updated drop
            log.info("Decremented inventory for drop: {}, available inventory: {}", dropId, drop.getAvailableInventory());
            return true;
        }
        return false;
    }
}
