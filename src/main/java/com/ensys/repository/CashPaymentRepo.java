package com.ensys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ensys.model.CashPayment;

public interface CashPaymentRepo extends JpaRepository<CashPayment, Long> {
    CashPayment findTopByOrderByIdDesc();
}
