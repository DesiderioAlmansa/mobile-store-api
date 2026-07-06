package com.itx.mobilestore.interfaces.rest;

import com.itx.mobilestore.application.CartService;
import com.itx.mobilestore.application.dto.AddToCartRequest;
import com.itx.mobilestore.application.dto.AddToCartResponse;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/cart")
@Tag(name = "Cart", description = "Operaciones sobre la cesta")
public class CartController {

    private final CartService cartService;

    public CartController(CartService cartService) {
        this.cartService = cartService;
    }

    @PostMapping
    @Operation(summary = "Añadir un producto a la cesta")
    public AddToCartResponse addToCart(@Valid @RequestBody AddToCartRequest request) {
        return cartService.addToCart(request);
    }
}