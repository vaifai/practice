package com.example.practice1.models;

import lombok.*;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbBean;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbPartitionKey;
import software.amazon.awssdk.enhanced.dynamodb.mapper.annotations.DynamoDbSortKey;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@DynamoDbBean
public class Drop {
    private String dropId;           // UUID
    @NonNull
    private String creatorId;
    private Instant startTime;
    private Integer totalInventory;
    private Integer availableInventory;
    private Long version;            // For optimistic locking
    private Instant createdAt;

    @DynamoDbPartitionKey
    public String getDropId() {
        return dropId;
    }

    @DynamoDbSortKey
    public String getCreatorId() {
        return creatorId;
    }
}
