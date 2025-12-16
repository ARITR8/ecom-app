package ecom.app.ecom_app.order.service;

import java.math.BigDecimal;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import lombok.RequiredArgsConstructor;

import ecom.app.ecom_app.order.model.Order;
import ecom.app.ecom_app.order.model.OrderItem;
import ecom.app.ecom_app.order.model.OrderStatus;
import ecom.app.ecom_app.order.dto.OrderResponse;
import ecom.app.ecom_app.order.dto.OrderItemDTO;
import ecom.app.ecom_app.order.repository.OrderRepository;
import ecom.app.ecom_app.cart.model.CartItem;
import ecom.app.ecom_app.cart.service.CartService;
import ecom.app.ecom_app.user.model.User;
import ecom.app.ecom_app.user.repository.UserRepository;

@Service
@RequiredArgsConstructor
public class OrderService {
    private final OrderRepository orderRepository;
    private final CartService cartService;
    private final UserRepository userRepository;
    
    @Transactional
    public Optional<OrderResponse> createOrder(String userId) {
        // Validation 1: Check if cart has items
        List<CartItem> cartItems = cartService.getCart(userId);
        if (cartItems.isEmpty()) {
            return Optional.empty();
        }
        
        // Validation 2: Check if user exists
        Optional<User> userOpt = userRepository.findById(userId);
        if (userOpt.isEmpty()) {
            return Optional.empty();
        }
        User user = userOpt.get();
        
        // Calculate total price from cart items
        BigDecimal totalPrice = cartItems.stream()
                .map(CartItem::getPrice)
                .reduce(BigDecimal.ZERO, BigDecimal::add);
        
        // Create order
        Order order = new Order();
        order.setUser(user);
        order.setTotalAmount(totalPrice);
        order.setOrderStatus(OrderStatus.CONFIRMED);
        
        // Convert cart items to order items
        List<OrderItem> orderItems = cartItems.stream()
                .map(item -> new OrderItem(
                        null,  // ID will be auto-generated
                        item.getProduct(),
                        item.getQuantity(),
                        item.getPrice(),
                        order  // Link to order
                ))
                .collect(Collectors.toList());
        
        order.setItems(orderItems);
        
        // Save order (cascade will save order items)
        Order savedOrder = orderRepository.save(order);
        
        // Clear the cart after order is placed
        cartService.clearCart(userId);
        
        // Convert Order to OrderResponse
        // Use savedOrder.getItems() - they should be loaded within the transaction
        return Optional.of(mapToOrderResponse(savedOrder));
    }
    
    // Helper method: Convert Order entity to OrderResponse DTO
    private OrderResponse mapToOrderResponse(Order order) {
        // Ensure items are loaded (they should be within the transaction)
        List<OrderItem> items = order.getItems();
        if (items == null || items.isEmpty()) {
            // If items are not loaded, return empty list
            return new OrderResponse(
                    order.getId(),
                    order.getTotalAmount(),
                    order.getOrderStatus(),
                    List.of(),
                    order.getCreatedAt()
            );
        }
        
        List<OrderItemDTO> orderItemDTOs = items.stream()
                .map(item -> new OrderItemDTO(
                        item.getId(),
                        item.getProduct().getId(),
                        item.getQuantity(),
                        item.getPrice(),
                        item.getPrice().multiply(BigDecimal.valueOf(item.getQuantity()))  // subtotal
                ))
                .collect(Collectors.toList());
        
        return new OrderResponse(
                order.getId(),
                order.getTotalAmount(),
                order.getOrderStatus(),
                orderItemDTOs,
                order.getCreatedAt()
        );
    }
}