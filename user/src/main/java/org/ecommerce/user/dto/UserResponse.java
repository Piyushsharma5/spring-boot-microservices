package org.ecommerce.user.dto;

import com.fasterxml.jackson.annotation.JsonPropertyOrder;
import lombok.Data;
import org.ecommerce.user.model.UserRole;

@Data
@JsonPropertyOrder({

        "id",

        "keycloakId",

        "firstName",

        "lastName",

        "email",

        "phone",

        "role",

        "address"

})
public class UserResponse {
    private String id;
    private String keycloakId;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDTO address;
}
