package com.klef.fsad.exam;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ClientDemo implements CommandLineRunner
{

    @Autowired
    PaymentRepository repo;

    public static void main(String[] args)
    {
        SpringApplication.run(ClientDemo.class, args);
    }

    @Override
    public void run(String... args) throws Exception
    {

        // Insert record
        Payment p = new Payment();
        p.setId(1);
        p.setName("Dhatri");
        p.setDate("2026-03-13");
        p.setStatus("Completed");
        p.setAmount(5000);

        repo.save(p);

        System.out.println("Payment inserted");

        // Delete using HQL
        repo.deletePaymentById(1);

        System.out.println("Payment deleted");

    }
}