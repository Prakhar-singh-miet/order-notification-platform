package com.example.order.service.exception;

public class OrderNotFoundException extends RuntimeException{
     public OrderNotFoundException(Long id)
     {
           super("order not found with id"+id);
     }

}
