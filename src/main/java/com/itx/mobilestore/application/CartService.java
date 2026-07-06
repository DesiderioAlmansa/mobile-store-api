package com.itx.mobilestore.application;

import com.itx.mobilestore.application.dto.AddToCartRequest;
import com.itx.mobilestore.application.dto.AddToCartResponse;
import com.itx.mobilestore.domain.model.CartItem;
import com.itx.mobilestore.domain.repository.CartRepository;
import org.springframework.stereotype.Service;

import java.util.UUID;

@Service
public class CartService {

    private final CartRepository cartRepository;

    public CartService(CartRepository cartRepository) {
        this.cartRepository = cartRepository;
    }

    public AddToCartResponse addToCart(AddToCartRequest request) {
        CartItem item = new CartItem(UUID.randomUUID().toString(), request.id(), request.colorCode(), request.storageCode());
        cartRepository.getCart().addItem(item);
        return new AddToCartResponse(cartRepository.getCart().getCount());
    }
}