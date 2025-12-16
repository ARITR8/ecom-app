package ecom.app.ecom_app.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ecom.app.ecom_app.order.model.Order;

@Repository
public interface OrderRepository extends JpaRepository<Order, Long> {
    // All CRUD methods automatically available:
    // - save(Order order)
    // - findById(Long id)
    // - findAll()
    // - deleteById(Long id)
    // - count()
    // - existsById(Long id)
    // - And many more!
}