package com.brainstrommer.ecom_app.service;

import com.brainstrommer.ecom_app.dto.ProductRequest;
import com.brainstrommer.ecom_app.dto.ProductResponse;
import com.brainstrommer.ecom_app.model.Product;
import com.brainstrommer.ecom_app.repository.ProductRepositoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.lang.classfile.instruction.ReturnInstruction;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepositoryService productRepositoryService;

    public Optional<ProductResponse> findProductById(Long id) {
        ProductResponse productResponse =  new ProductResponse();
        return productRepositoryService.findById(id)
                .map(product -> {
                    mapToProductResponse(product,productResponse);
                    return productResponse;
                });
    }

    public ProductResponse createProduct(ProductRequest productRequest) {
        Product product = new Product();
        mapProductRequestToProduct(product, productRequest);
        ProductResponse productResponse =  new ProductResponse();
        mapToProductResponse(productRepositoryService.save(product), productResponse);
        return productResponse;
    }

    public List<ProductResponse> fetchProducts() {
        return productRepositoryService.findByActiveTrue()
                .stream().map( product -> {
                    ProductResponse productResponse = new ProductResponse();
                    mapToProductResponse(product,productResponse);
                    return productResponse;
                }).collect(Collectors.toList());
    }

    private void mapProductRequestToProduct(Product product , ProductRequest productRequest) {
        product.setCategory(productRequest.getCategory());
        product.setDescription(productRequest.getDescription());
        product.setImageUrl(productRequest.getImageUrl());
        product.setName(productRequest.getName());
        product.setPrice(productRequest.getPrice());
        product.setStockQuantity(productRequest.getStockQuantity());
        product.setActive(productRequest.isActive());
    }

    private void mapToProductResponse(Product product, ProductResponse productResponse) {

        productResponse.setCategory(product.getCategory());
        productResponse.setDescription(product.getDescription());
        productResponse.setImageUrl(product.getImageUrl());
        productResponse.setName(product.getName());
        productResponse.setPrice(product.getPrice());
        productResponse.setStockQuantity(product.getStockQuantity());
        productResponse.setActive(product.isActive());
        productResponse.setId(product.getId());

    }

    public Optional<ProductResponse> updateProduct(ProductRequest productRequest, Long id) {

        return productRepositoryService.findById(id)
                .map(product -> {
                    mapProductRequestToProduct(product , productRequest);
                    productRepositoryService.save(product);
                    ProductResponse productResponse = new ProductResponse();
                    mapToProductResponse(product,productResponse);
                    return productResponse;
                });

    }

    public boolean deleteProduct(Long id) {
        productRepositoryService.findById(id)
                .map(product -> Boolean.TRUE)
                .orElse(Boolean.FALSE);

        return false;
    }


    public List<ProductResponse> searchProduct(String keyword) {
        return productRepositoryService.searchProductByKeyword(keyword)
                .stream().map(product -> {
                    ProductResponse productResponse = new ProductResponse();
                    mapToProductResponse(product,productResponse);
                    return productResponse;
                }).collect(Collectors.toList());
    }
}
