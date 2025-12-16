package ecom.app.ecom_app.cart.repository;

import java.util.List;
import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ecom.app.ecom_app.cart.model.CartItem;
import ecom.app.ecom_app.user.model.User;
import ecom.app.ecom_app.product.model.Product;

@Repository
public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    // JPA Convention Method: findByUserAndProduct
    // JPA automatically generates: SELECT * FROM cart_item WHERE user_id = ? AND product_id = ?
    Optional<CartItem> findByUserAndProduct(User user, Product product);
    
    // JPA Convention Method: findByUser
    // JPA automatically generates: SELECT * FROM cart_item WHERE user_id = ?
    List<CartItem> findByUser(User user);
    
    // JPA Convention Method: deleteByUserAndProduct
    // JPA automatically generates: DELETE FROM cart_item WHERE user_id = ? AND product_id = ?
    void deleteByUserAndProduct(User user, Product product);

    // JPA Convention Method: deleteByUser
    // JPA automatically generates: DELETE FROM cart_item WHERE user_id = ?
    void deleteByUser(User user);
    
    // All CRUD methods automatically available:
    // - save(CartItem cartItem)
    // - findById(Long id)
    // - findAll()
    // - deleteById(Long id)
    // - count()
    // - existsById(Long id)
    // - And many more!
}