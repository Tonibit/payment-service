package com.kafka.paymentservice.producer;

import com.kafka.paymentservice.domain.event.PaymentEvent;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Component;

@Component
public class PaymentProducer {
  private final KafkaTemplate<String, PaymentEvent> kafkaTemplate;

  public PaymentProducer(KafkaTemplate<String, PaymentEvent> kafkaTemplate) {
    this.kafkaTemplate = kafkaTemplate;
  }

  public void sendPaymentEvent(PaymentEvent paymentEvent) {
    kafkaTemplate.send("payments", paymentEvent.getPaymentId(), paymentEvent);
  }

//  public void sendPaymentProcessed(PaymentProcessedEvent event) {
//
//    EventEnvelope<PaymentProcessedEvent> envelope =
//        new EventEnvelope<>("PAYMENT_PROCESSED", event);
//
//    kafkaTemplate.send("payments", event.getOrderId(), event);
//  }
//
//  public void sendPaymentDeclined(PaymentDeclinedEvent event) {
//
//    EventEnvelope<PaymentDeclinedEvent> envelope =
//        new EventEnvelope<>("PAYMENT_DECLINED", event);
//
//    kafkaTemplate.send("payments", event.getOrderId(), event);
//  }
}
