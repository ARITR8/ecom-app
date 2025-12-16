package ecom.app.ecom_app.cart.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import ecom.app.ecom_app.cart.model.CartItem;
import ecom.app.ecom_app.cart.dto.CartItemRequest;
import ecom.app.ecom_app.cart.repository.CartItemRepository;
import ecom.app.ecom_app.product.model.Product;
import ecom.app.ecom_app.product.repository.ProductRepository;
import ecom.app.ecom_app.user.model.User;
import ecom.app.ecom_app.user.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class CartService {
    private final ProductRepository productRepository;
    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    
    public boolean addToCart(String userId, CartItemRequest request) {
        // Validation 1: Check if product exists
        Optional<Product> productOpt = productRepository.findById(request.getProductId());
        if (productOpt.isEmpty()) {
            return false;
        }
        Product product = productOpt.get();
        
        // Validation 2: Check stock quantity
        if (product.getQuantity() < request.getQuantity()) {
            return false;
        }
        
        // Validation 3: Check if user exists
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return false;
        }
        User user = userOpt.get();
        
        // Check if cart item already exists for this user and product
        Optional<CartItem> existingCartItemOpt = cartItemRepository.findByUserAndProduct(user, product);
        
        if (existingCartItemOpt.isPresent()) {
            // Update existing cart item - add to existing quantity
            CartItem existingCartItem = existingCartItemOpt.get();
            existingCartItem.setQuantity(existingCartItem.getQuantity() + request.getQuantity());
            existingCartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(existingCartItem.getQuantity())));
            cartItemRepository.save(existingCartItem);
        } else {
            // Create new cart item
            CartItem cartItem = new CartItem();
            cartItem.setUser(user);
            cartItem.setProduct(product);
            cartItem.setQuantity(request.getQuantity());
            cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(request.getQuantity())));
            cartItemRepository.save(cartItem);
        }
        
        return true;
    }
    
    // Get cart for a user
    public List<CartItem> getCart(String userId) {
        return userRepository.findById(userId)
                .map(user -> cartItemRepository.findByUser(user))
                .orElse(List.of());
    }
    
    @Transactional
    public boolean deleteItemFromCart(String userId, Long productId) {
        // Validation: Check if product exists
        Optional<Product> productOpt = productRepository.findById(productId);
        
        // Validation: Check if user exists
        Optional<User> userOpt = userRepository.findById(userId);
        
        // If both product and user exist, delete the cart item
        if (productOpt.isPresent() && userOpt.isPresent()) {
            cartItemRepository.deleteByUserAndProduct(userOpt.get(), productOpt.get());
            return true;
        }
        
        return false;
    }
    
    // Clear cart for a user
    public void clearCart(String userId) {
        userRepository.findById(userId)
                .ifPresent(user -> cartItemRepository.deleteByUser(user));
    }
}