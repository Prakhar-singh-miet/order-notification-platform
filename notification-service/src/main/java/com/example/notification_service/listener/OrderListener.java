package com.example.notification_service.listener;

import org.springframework.jms.annotation.JmsListener;
import org.springframework.stereotype.Component;

@Component
public class OrderListener {

    @JmsListener(destination = "orders")
    public void onMessage(String message)
    {
         System.out.println("msg mil gya hai "+message);
    }


}
