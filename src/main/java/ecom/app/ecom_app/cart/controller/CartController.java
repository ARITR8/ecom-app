package ecom.app.ecom_app.cart.controller;

import org.springframework.web.bind.annotation.RestController;
import org.springframework.http.ResponseEntity;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestHeader;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;

import java.util.List;

import ecom.app.ecom_app.cart.model.CartItem;
import ecom.app.ecom_app.cart.dto.CartItemRequest;
import ecom.app.ecom_app.cart.service.CartService;
import lombok.RequiredArgsConstructor;

@RestController
@RequestMapping("/api/cart")
@RequiredArgsConstructor
public class CartController {
    private final CartService cartService;
    
    // Add product to cart endpoint
    @PostMapping
    public ResponseEntity<String> addToCart(
            @RequestHeader("X-User-Id") String userId,
            @RequestBody CartItemRequest request) {
        
        boolean added = cartService.addToCart(userId, request);
        
        if (!added) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST)
                    .body("Product out of stock or user not found or product not found");
        }
        
        return ResponseEntity.status(HttpStatus.CREATED).build();
    }
    
    // Get cart endpoint
    @GetMapping
    public ResponseEntity<List<CartItem>> getCart(
            @RequestHeader("X-User-Id") String userId) {
        
        return ResponseEntity.ok(cartService.getCart(userId));
    }
    
    // Remove item from cart endpoint
    @DeleteMapping("/items/{productId}")
    public ResponseEntity<Void> removeFromCart(
            @RequestHeader("X-User-Id") String userId,
            @PathVariable Long productId) {
        
        boolean deleted = cartService.deleteItemFromCart(userId, productId);
        
        return deleted 
            ? ResponseEntity.noContent().build() 
            : ResponseEntity.notFound().build();
    }
}