package com.example.practice1.models;



import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;
import lombok.NonNull;
import org.springframework.data.annotation.Id;
import org.springframework.data.annotation.Version;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.Instant;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "drops")
public class Drop {
    @Id
    private String dropId;           // UUID
    @NonNull
    @Indexed(unique = true)
    private String creatorId;

    private Instant startTime;
    private Integer totalInventory;
    private Integer availableInventory;

    @Version
    private Long version;            // For optimistic locking
    private Instant createdAt;
}
