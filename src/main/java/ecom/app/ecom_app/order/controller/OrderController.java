package ecom.app.ecom_app.order.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestMapping;

import ecom.app.ecom_app.order.dto.OrderResponse;
import ecom.app.ecom_app.order.service.OrderService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/orders")
@RequiredArgsConstructor
public class OrderController {
    private final OrderService orderService;
    
    // Create order endpoint
    @PostMapping
    public ResponseEntity<OrderResponse> createOrder(
            @RequestHeader("X-User-Id") String userId) {
        
        return orderService.createOrder(userId)
                .map(orderResponse -> 
                    new ResponseEntity<>(orderResponse, HttpStatus.CREATED))
                .orElse(ResponseEntity.badRequest().build());
    }
}