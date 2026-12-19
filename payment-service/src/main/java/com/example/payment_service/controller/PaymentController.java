package com.example.payment_service.controller;

import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
 @RequestMapping("/payments")
public class PaymentController {

    public record PaymentRequest(Long orderId,int amount){}
    public record  PaymentResponse(Long orderId,String status){}

    @PostMapping
    public PaymentResponse pay(@RequestBody PaymentRequest paymentRequest)
    {
        System.out.println("Payment aya Order"+ paymentRequest.orderId+" "+"amount"+paymentRequest.amount);
        return new PaymentResponse(paymentRequest.orderId, "SUCCESS");
    }

}
