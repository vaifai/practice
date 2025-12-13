package com.example.practice1.constants;

public class Constants {

        // DynamoDB Table
        public static final String DROPS_TABLE_NAME = "Drops";

        // Common Attribute Keys
        public static final String PARTITION_KEY = "PK";
        public static final String SORT_KEY = "SK";
        public static final String ENTITY_TYPE = "entityType";

        // Entity Prefixes
        public static final String DROP_PREFIX = "DROP#";
        public static final String USER_PREFIX = "USER#";

        // Drop-Specific Attributes
        public static final String DROP_METADATA = "METADATA";
        public static final String DROP_ID = "dropId";
        public static final String CREATOR_ID = "creatorId";
        public static final String START_TIME = "startTime";
        public static final String TOTAL_INVENTORY = "totalInventory";
        public static final String AVAILABLE_INVENTORY = "availableInventory";
        public static final String VERSION = "version";
        public static final String CREATED_AT = "createdAt";

        // Reservation-Specific Attributes
        public static final String RESERVATION_ID = "reservationId";
        public static final String USER_ID = "userId";
        public static final String RESERVATION_STATUS = "status";
        public static final String CLAIMED_AT = "claimedAt";
        public static final String EXPIRES_AT = "expiresAt";

}
