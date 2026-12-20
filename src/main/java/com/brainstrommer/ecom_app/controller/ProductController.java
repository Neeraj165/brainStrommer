package com.brainstrommer.ecom_app.controller;


import com.brainstrommer.ecom_app.dto.ProductRequest;
import com.brainstrommer.ecom_app.dto.ProductResponse;
import com.brainstrommer.ecom_app.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequestMapping("/api/products")
@RestController
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @GetMapping("/{id}")
    public ResponseEntity<ProductResponse> getProduct(@PathVariable Long id) {
        return productService.findProductById(id)
                .map(product -> new ResponseEntity<>(product , HttpStatus.CREATED))
                .orElseGet( () -> new ResponseEntity("Requested product not found !!", HttpStatus.NOT_FOUND));
    }

    @GetMapping()
    public ResponseEntity<List<ProductResponse>> getProducts() {
        return new ResponseEntity<>(productService.fetchProducts(), HttpStatus.OK);
    }

    @GetMapping("/search")
    public ResponseEntity<List<ProductResponse>> searchProduct(@RequestParam String keyword) {
        return new ResponseEntity<>(productService.searchProduct(keyword), HttpStatus.OK);
    }

    @PostMapping()
    public ResponseEntity<ProductResponse> createProduct(@RequestBody ProductRequest product) {
        ProductResponse savedProduct = productService.createProduct(product);
        return new ResponseEntity<>(savedProduct, HttpStatus.CREATED);

    }

    @PutMapping("/{id}")
    public ResponseEntity<ProductResponse> updateProduct(@RequestBody ProductRequest productRequest, @PathVariable Long id) {
        return productService.updateProduct(productRequest, id)
                .map(productResponse -> new ResponseEntity<>(productResponse, HttpStatus.OK))
                .orElseGet(() -> ResponseEntity.notFound().build());
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> deleteProduct(@PathVariable Long id) {
        boolean isDeleted = productService.deleteProduct(id);
        return isDeleted == true ? ResponseEntity.noContent().build()
                : ResponseEntity.notFound().build();
    }
}
