package com.itx.mobilestore.interfaces.rest;

import com.itx.mobilestore.domain.exception.ProductNotFoundException;
import org.junit.jupiter.api.Test;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;

import java.util.Map;

import static org.junit.jupiter.api.Assertions.assertEquals;

class GlobalExceptionHandlerTest {

    private final GlobalExceptionHandler handler = new GlobalExceptionHandler();

    @Test
    void shouldReturn404WhenProductIsNotFound() {
        ResponseEntity<Map<String, String>> response =
                handler.handleNotFound(new ProductNotFoundException("404"));

        assertEquals(HttpStatus.NOT_FOUND, response.getStatusCode());
        assertEquals("Product not found: 404", response.getBody().get("error"));
    }
}