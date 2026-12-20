package com.brainstrommer.ecom_app.dto;

import lombok.Data;

import java.math.BigDecimal;


@Data
public class ProductResponse {
    private boolean active;
    private String name;
    private String description;
    private String imageUrl;
    private Integer stockQuantity;
    private String category;
    private BigDecimal price;
    private Long id;

}
