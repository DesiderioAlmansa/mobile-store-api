package com.itx.mobilestore.application;

import com.itx.mobilestore.application.dto.AddToCartRequest;
import com.itx.mobilestore.application.dto.AddToCartResponse;
import com.itx.mobilestore.domain.model.Cart;
import com.itx.mobilestore.domain.repository.CartRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.mockito.Mockito.mock;
import static org.mockito.Mockito.when;

class CartServiceTest {

    private CartRepository cartRepository;
    private CartService cartService;

    @BeforeEach
    void setUp() {
        cartRepository = mock(CartRepository.class);
        cartService = new CartService(cartRepository);
    }

    @Test
    void shouldAddItemAndReturnCount() {
        Cart cart = new Cart();
        when(cartRepository.getCart()).thenReturn(cart);

        AddToCartRequest request = new AddToCartRequest("1", "1000", "2000");

        AddToCartResponse response = cartService.addToCart(request);

        assertEquals(1, response.count());
        assertEquals(1, cart.getCount());
    }
}