package com.kafka.paymentservice.consumer;

import com.kafka.paymentservice.domain.event.OrderEvent;
import com.kafka.paymentservice.service.PaymentService;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Component;

@Component
public class OrderConsumer {

  private final PaymentService paymentService;

  public OrderConsumer(PaymentService paymentService) {
    this.paymentService = paymentService;
  }

  @KafkaListener(topics = "orders", groupId = "payment-service")
  public void processOrder(OrderEvent orderEvent) {
    if ("VALIDATED".equals(orderEvent.getStatus())) {
      paymentService.processPayment(orderEvent);
    }
  }
//
//  @KafkaListener(topics = "orders", groupId = "payment-service")
//  public void consume(EventEnvelope envelope) {
//    if ("ORDER_VALIDATED".equals(envelope.getEventType())) {
//
//      OrderValidatedEvent event =
//          (OrderValidatedEvent) envelope.getPayload();
//
//      paymentService.processPayment(event);
//    }
//  }
}
