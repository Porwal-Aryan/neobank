package com.aryan.neobank.service;

import com.aryan.neobank.dto.request.PaymentRequest;
import com.aryan.neobank.entity.Payment;
import com.aryan.neobank.repository.PaymentRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;

@Service
public class PaymentService {

    private PaymentRepository paymentRepository;

    public PaymentService(PaymentRepository paymentRepository){
        this.paymentRepository = paymentRepository;
    }

    public String makePayment(PaymentRequest request){
        Payment payment = new Payment();

        payment.setSender(request.getSender());
        payment.setReceiver(request.getReceiver());
        payment.setAmount(request.getAmount());
        payment.setCreatedAt(LocalDateTime.now());

        paymentRepository.save(payment);

        return "Payment Created Successfully";
    }
}
