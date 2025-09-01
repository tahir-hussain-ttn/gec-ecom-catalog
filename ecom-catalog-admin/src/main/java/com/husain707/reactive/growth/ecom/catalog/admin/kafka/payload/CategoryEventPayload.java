package com.husain707.reactive.growth.ecom.catalog.admin.kafka.payload;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDateTime;
import java.util.UUID;

@Data
@Builder
public class CategoryEventPayload {

    @JsonProperty("data")
    private CategoryEventData data;

    @JsonProperty("event_type")
    private String eventType;

    @JsonProperty("event_id")
    private UUID eventId;

    @JsonProperty("event_timestamp")
    private LocalDateTime eventTimestamp;
}