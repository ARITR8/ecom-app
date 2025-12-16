package ecom.app.ecom_app.user.dto;

import ecom.app.ecom_app.user.model.UserRole;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class UserResponse {
    private String id;              // Include ID in response
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDTO address;     // Nested DTO
    
    // NO createdAt, updatedAt - hidden from API!
}