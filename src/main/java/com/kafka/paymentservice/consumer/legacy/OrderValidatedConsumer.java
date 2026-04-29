package com.kafka.paymentservice.consumer.legacy;

import com.kafka.paymentservice.service.PaymentService;
import org.springframework.stereotype.Component;

@Component
public class OrderValidatedConsumer {

  private final PaymentService paymentService;

  public OrderValidatedConsumer(PaymentService paymentService) {
    this.paymentService = paymentService;
  }
//
//
//  @KafkaListener(topics = "orders", groupId = "payment-service")
//  public void handle(OrderEvent event) {
//    paymentService.processPayment(event);
//  }

}
