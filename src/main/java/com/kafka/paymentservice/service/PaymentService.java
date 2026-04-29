package com.kafka.paymentservice.service;

import com.kafka.paymentservice.domain.entity.PaymentEntity;
import com.kafka.paymentservice.domain.entity.PaymentStatus;
import com.kafka.paymentservice.domain.event.OrderEvent;
import com.kafka.paymentservice.domain.event.PaymentEvent;
import com.kafka.paymentservice.producer.PaymentProducer;
import com.kafka.paymentservice.repository.PaymentRepository;
import java.time.LocalDateTime;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@Transactional
public class PaymentService {

  private final PaymentProducer paymentProducer;
  private final PaymentRepository paymentRepository;

  public PaymentService(PaymentProducer paymentProducer, PaymentRepository paymentRepository) {
    this.paymentProducer = paymentProducer;
    this.paymentRepository = paymentRepository;
  }

//  public void processPayment(OrderEntity orderId) {
//    PaymentEntity paymentEntity = savePayment(orderId);
//    if (!validation(paymentEntity)) {
//      paymentEntity.setStatus(PaymentStatus.FAILED);
//    }
//    System.out.println("Payment is Validated with Status" + paymentEntity.getStatus());
//
//    paymentProducer.publishPaymentEvent(paymentEntity);
//    System.out.println("Payment is produced");
//  }

  @Transactional
  public void processPayment(OrderEvent orderEvent) {
    PaymentEntity paymentEntity = savePayment(orderEvent);

    boolean paymentSuccess = validation(paymentEntity);

    PaymentEvent paymentEvent = new PaymentEvent();
    paymentEvent.setPaymentId(paymentEntity.getId().toString());
    paymentEvent.setOrderId(orderEvent.getOrderId());
    paymentEvent.setTotalPrice(orderEvent.getTotalPrice());

    if (paymentSuccess) {
//      PaymentProcessedEvent processed = new PaymentProcessedEvent();
//      processed.setOrderId(orderEvent.getOrderId());
//      processed.setPaymentId(paymentEntity.toString());
//      processed.setAmount(orderEvent.getTotalPrice());
//
//      paymentProducer.sendPaymentProcessed(processed);
      paymentEvent.setStatus(PaymentStatus.PROCESSED.name());
    } else {
//      PaymentDeclinedEvent declined = new PaymentDeclinedEvent();
//      declined.setOrderId(orderEvent.getOrderId());
//      declined.setReason("Insufficient funds");
//
//      paymentProducer.sendPaymentDeclined(declined);
      paymentEvent.setStatus(PaymentStatus.DECLINED.name());
      paymentEvent.setReason("Insufficient funds");
    }
    System.out.println("Payment is Validated with Status: " + paymentEntity.getStatus());

    paymentProducer.sendPaymentEvent(paymentEvent);
    System.out.println("Payment is produced");
  }

  public PaymentEntity savePayment(OrderEvent orderEvent) {
    PaymentEntity entity = new PaymentEntity();
    entity.setCreatedDate(LocalDateTime.now());
    entity.setLastModifiedDate(LocalDateTime.now());
    entity.setStatus(PaymentStatus.REQUESTED);
    entity.setOrderId(orderEvent.getOrderId());
    entity.setPriceToPay(orderEvent.getTotalPrice());
    return paymentRepository.save(entity);
  }

  public boolean validation(PaymentEntity paymentEntity) {
    //TODO Make a storage or thread to wait until rest controller will be called with users total
    // sum in account and compare - if enough money than proceed if not failed
    return Math.random() > 0.2;
  }
}
