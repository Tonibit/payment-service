package com.kafka.paymentservice.domain.event.legacy;

import java.time.Instant;
import java.util.UUID;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class EventEnvelope<T> {

  private String eventId;
  private String eventType;
  private Instant timestamp;
  private T payload;

  public EventEnvelope(String eventType, T payload) {
    this.eventId = UUID.randomUUID().toString();
    this.eventType = eventType;
    this.timestamp = Instant.now();
    this.payload = payload;
  }
}
