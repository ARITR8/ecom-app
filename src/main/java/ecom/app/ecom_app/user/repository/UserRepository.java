package ecom.app.ecom_app.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;
import ecom.app.ecom_app.user.model.User;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    // That's all! All CRUD methods are automatically available:
    // - save(User user)
    // - findById(String id)
    // - findAll()
    // - deleteById(String id)
    // - count()
    // - existsById(String id)
    // - And many more!
}