package com.example.order.service.service;


import com.example.order.service.dto.OrderRequest;
import com.example.order.service.dto.OrderResponse;
import com.example.order.service.dto.PaymentRequest;
import com.example.order.service.dto.PaymentResponse;
import com.example.order.service.exception.OrderNotFoundException;
import com.example.order.service.model.Order;
import com.example.order.service.repository.OrderRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.jms.core.JmsTemplate;
import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class OrderService {

    private final OrderRepository orderRepository;
    private final JmsTemplate jmsTemplate;
    private final RestTemplate restTemplate;
    private final String paymentUrl;

     public OrderService(OrderRepository orderRepository, JmsTemplate jmsTemplate, RestTemplate restTemplate,
                         @Value("${payment.service.url}") String paymentUrl)
     {
          this.orderRepository=orderRepository;
          this.jmsTemplate=jmsTemplate;
          this.restTemplate=restTemplate;
          this.paymentUrl=paymentUrl;
     }

     private OrderResponse toResponse(Order order)
     {
           return new OrderResponse(order.getId(),
                    order.getProduct(),
                   order.getStatus());
     }

     private Order findOrder(Long id)
     {
         return orderRepository.findById(id).orElseThrow(()->new OrderNotFoundException(id));
     }
      public List<OrderResponse> getALl()
      {
          List<OrderResponse> result=new ArrayList<>();
            for(Order order: orderRepository.findAll())
            {
                result.add(toResponse(order));
            }
             return result;
      }
      public OrderResponse getById(Long id)
      {
            return toResponse(findOrder(id));
      }

      public OrderResponse createOrder(OrderRequest request)
      {
            Order order=new Order();
            order.setCustomerName(request.customerName());
            order.setProduct(request.product());
            order.setQuantity(request.quantity());
            Order saved=orderRepository.save(order);
          PaymentResponse payment=restTemplate.postForObject(
                  paymentUrl,new PaymentRequest(saved.getId(), saved.getQuantity()*100),
          PaymentResponse.class );

          if(payment!=null&&"SUCCESS".equals(payment.status())){
              saved.setStatus("PAID");
          }
          else
               saved.setStatus("PAYMENT_FAILED");

            jmsTemplate.convertAndSend("orders",
                    "Order created : id"+saved.getId()+", product="+saved.getProduct());
            System.out.println("msg bheja orders queue me");

            return toResponse(saved);
      }
      public OrderResponse updateOrder(OrderRequest request,Long id)
      {
           Order order=findOrder(id);
            order.setCustomerName(request.customerName());
            order.setQuantity(request.quantity());
            order.setProduct(request.product());

             return toResponse(orderRepository.save(order));
      }
      public void deleteOrder(Long id)
      {

           orderRepository.delete(findOrder(id));
      }










}
