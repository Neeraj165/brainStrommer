package com.brainstrommer.ecom_app.controller;

import com.brainstrommer.ecom_app.dto.CartRequest;
import com.brainstrommer.ecom_app.service.CartService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RequestMapping("/api/cart")
@RestController
@RequiredArgsConstructor
public class CartController {

    private final CartService cartService;

    @PostMapping
    public ResponseEntity addToCart(@RequestHeader("X-USER-ID") Long userId ,
                                            @RequestBody CartRequest cartRequest) {

        boolean added = cartService.addToCart(userId, cartRequest);
        return added == true ? ResponseEntity.status(HttpStatus.CREATED).build()
                : new ResponseEntity(" user or product is null or request quantity is not available",
                HttpStatus.BAD_REQUEST);
    }
}
