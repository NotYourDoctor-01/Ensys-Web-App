package com.ensys.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import com.ensys.model.Installment;

public interface InstallmentRepo extends JpaRepository<Installment, Long> {
    Installment findTopByOrderByIdDesc();
}
