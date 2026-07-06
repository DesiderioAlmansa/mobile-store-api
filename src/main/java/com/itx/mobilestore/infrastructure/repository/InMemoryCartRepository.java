package com.itx.mobilestore.infrastructure.repository;

import com.itx.mobilestore.domain.model.Cart;
import com.itx.mobilestore.domain.repository.CartRepository;
import org.springframework.stereotype.Repository;

@Repository
public class InMemoryCartRepository implements CartRepository {
    private final Cart cart = new Cart();

    @Override
    public Cart getCart() { return cart; }
}