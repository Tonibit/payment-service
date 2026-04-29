package com.kafka.paymentservice.repository;

import com.kafka.paymentservice.domain.entity.PaymentEntity;
import java.util.List;
import java.util.Optional;
import java.util.UUID;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaymentRepository extends JpaRepository<PaymentEntity, UUID> {

  List<PaymentEntity> findAll();

  Optional<PaymentEntity> findById(UUID uuid);

  PaymentEntity save(PaymentEntity paymentEntity);

  void deleteById(UUID id);

  void delete(PaymentEntity paymentEntity);
}
