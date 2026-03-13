package com.klef.fsad.exam;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import jakarta.transaction.Transactional;

public interface PaymentRepository extends JpaRepository<Payment,Integer>
{

    @Transactional
    @Modifying
    @Query("delete from Payment p where p.id = :pid")
    void deletePaymentById(@Param("pid") int pid);

}