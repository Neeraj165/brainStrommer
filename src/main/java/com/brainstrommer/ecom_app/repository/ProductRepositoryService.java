package com.brainstrommer.ecom_app.repository;

import com.brainstrommer.ecom_app.model.Product;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ProductRepositoryService extends JpaRepository<Product, Long> {

}
