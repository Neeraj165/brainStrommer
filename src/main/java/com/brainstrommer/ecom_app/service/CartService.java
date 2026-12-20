package com.brainstrommer.ecom_app.service;

import com.brainstrommer.ecom_app.dto.CartRequest;
import com.brainstrommer.ecom_app.model.CartItem;
import com.brainstrommer.ecom_app.model.Product;
import com.brainstrommer.ecom_app.model.User;
import com.brainstrommer.ecom_app.repository.CartItemRepository;
import com.brainstrommer.ecom_app.repository.ProductRepositoryService;
import com.brainstrommer.ecom_app.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;

@Service
@RequiredArgsConstructor
public class CartService {

    private final CartItemRepository cartItemRepository;
    private final UserRepository userRepository;
    private final ProductRepositoryService productRepositoryService;

    public boolean addToCart(Long userId, CartRequest cartRequest) {

        User user = userRepository.findById(userId).map(u ->u)
                        .orElse(null);
        Product product = null;
        if(cartRequest.getProductId() != null) {
            product = productRepositoryService.findById(Long.valueOf(cartRequest.getProductId()))
                    .map(p -> p).orElse(null);
        }

        if(user == null || product == null ||
                product.getStockQuantity() < cartRequest.getQuantity()) {
           return false;
        }

        CartItem cartItem = mapToCartItem(user,product,cartRequest);
        cartItemRepository.save(cartItem);
        return true;
    }

    private CartItem mapToCartItem(User user, Product product,CartRequest cartRequest) {
        CartItem cartItem = new CartItem();
        cartItem.setProduct(product);
        cartItem.setUser(user);
        cartItem.setQuantity(cartRequest.getQuantity());
        cartItem.setPrice(product.getPrice().multiply(BigDecimal.valueOf(cartRequest.getQuantity())));
        return cartItem;
    }
}
