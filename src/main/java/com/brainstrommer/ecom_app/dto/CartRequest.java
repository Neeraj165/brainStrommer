package com.brainstrommer.ecom_app.dto;

import com.brainstrommer.ecom_app.model.Product;
import lombok.Data;

@Data
public class CartRequest {

    private String productId;
    private Integer quantity;
}
