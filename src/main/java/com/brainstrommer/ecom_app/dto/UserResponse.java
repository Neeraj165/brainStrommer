package com.brainstrommer.ecom_app.dto;

import com.brainstrommer.ecom_app.model.Address;
import com.brainstrommer.ecom_app.model.UserRole;
import lombok.Data;

@Data
public class UserResponse {

    private Long id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private UserRole role;
    private AddressDTO address;
}
