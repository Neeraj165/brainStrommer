package com.brainstrommer.ecom_app.dto;

import com.brainstrommer.ecom_app.model.Address;
import lombok.Data;

@Data
public class UserRequest {

    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private AddressDTO address;
}
