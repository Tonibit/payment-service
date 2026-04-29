package com.kafka.paymentservice.domain.event.legacy;

import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentDeclinedEvent {

  private String orderId;
  private String reason;

}
