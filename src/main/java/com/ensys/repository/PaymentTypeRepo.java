package com.ensys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ensys.model.PaymentType;

public interface PaymentTypeRepo extends JpaRepository<PaymentType, Long> {
    PaymentType findTopByOrderByIdDesc();
}