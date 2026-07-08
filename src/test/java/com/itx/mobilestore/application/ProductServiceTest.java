package com.itx.mobilestore.application;

import com.itx.mobilestore.application.dto.ProductDetailDto;
import com.itx.mobilestore.application.dto.ProductListDto;
import com.itx.mobilestore.domain.exception.ProductNotFoundException;
import com.itx.mobilestore.domain.model.Product;
import com.itx.mobilestore.domain.model.ProductOption;
import com.itx.mobilestore.domain.repository.ProductRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import java.util.List;
import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class ProductServiceTest {

    private ProductRepository productRepository;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productRepository = mock(ProductRepository.class);
        productService = new ProductService(productRepository);
    }

    @Test
    void shouldReturnAllProducts() {
        Product product = new Product(
                "1", "Acer", "Iconia", 170.0, "img.jpg",
                "CPU", "2 GB", "Android", "7.0", "3400", "2 cams", "191x101x9.4", "260",
                List.of(new ProductOption("2000", "16 GB")),
                List.of(new ProductOption("1000", "Black"))
        );

        when(productRepository.findAll()).thenReturn(List.of(product));

        List<ProductListDto> result = productService.getAllProducts();

        assertEquals(1, result.size());
        assertEquals("Acer", result.get(0).brand());
        assertEquals("Iconia", result.get(0).model());
    }

    @Test
    void shouldReturnProductDetailById() {
        Product product = new Product(
                "1", "Acer", "Iconia", 170.0, "img.jpg",
                "CPU", "2 GB", "Android", "7.0", "3400", "2 cams", "191x101x9.4", "260",
                List.of(new ProductOption("2000", "16 GB")),
                List.of(new ProductOption("1000", "Black"))
        );

        when(productRepository.findById("1")).thenReturn(Optional.of(product));

        ProductDetailDto result = productService.getProductById("1");

        assertEquals("1", result.id());
        assertEquals("Acer", result.brand());
        assertEquals("Iconia", result.model());
    }

    @Test
    void shouldThrowExceptionWhenProductDoesNotExist() {
        when(productRepository.findById("404")).thenReturn(Optional.empty());

        assertThrows(ProductNotFoundException.class, () -> productService.getProductById("404"));
    }
}