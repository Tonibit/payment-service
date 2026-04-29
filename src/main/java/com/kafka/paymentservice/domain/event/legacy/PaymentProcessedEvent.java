package com.kafka.paymentservice.domain.event.legacy;

import java.math.BigDecimal;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
public class PaymentProcessedEvent {

  private String orderId;
  private String paymentId;
  private BigDecimal amount;

}
