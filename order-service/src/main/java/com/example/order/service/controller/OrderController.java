package com.example.order.service.controller;

import com.example.order.service.dto.OrderRequest;
import com.example.order.service.dto.OrderResponse;
import com.example.order.service.model.Order;
import com.example.order.service.service.OrderService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService service;
  OrderController(OrderService service)
  {
        this.service=service;
  }

  @PostMapping
  public ResponseEntity<OrderResponse> create(@Valid @RequestBody OrderRequest request)
  {
      return ResponseEntity.status(HttpStatus.CREATED).body(service.createOrder(request));
  }
  @GetMapping
  public List<OrderResponse> getAll()
  {
        return service.getALl();
  }
  @PutMapping("/{id}")
  public OrderResponse update(@PathVariable Long id ,@Valid OrderRequest request)
  {
        return service.updateOrder(request, id);
  }
    @GetMapping("/{id}")
   public OrderResponse getById(Long id)
   {
          return service.getById(id);
   }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable Long id)
    {
          service.deleteOrder(id);
           return ResponseEntity.noContent().build();
    }


}
