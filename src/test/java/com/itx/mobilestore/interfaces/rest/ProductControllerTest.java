package com.itx.mobilestore.interfaces.rest;

import com.itx.mobilestore.application.ProductService;
import com.itx.mobilestore.application.dto.ProductDetailDto;
import com.itx.mobilestore.application.dto.ProductListDto;
import com.itx.mobilestore.domain.model.ProductOption;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.mockito.Mockito;
import org.springframework.http.MediaType;
import org.springframework.test.web.servlet.MockMvc;
import org.springframework.test.web.servlet.setup.MockMvcBuilders;

import java.util.List;

import static org.mockito.Mockito.when;
import static org.springframework.test.web.servlet.request.MockMvcRequestBuilders.get;
import static org.springframework.test.web.servlet.result.MockMvcResultMatchers.*;

class ProductControllerTest {

    private MockMvc mockMvc;
    private ProductService productService;

    @BeforeEach
    void setUp() {
        productService = Mockito.mock(ProductService.class);
        ProductController controller = new ProductController(productService);
        mockMvc = MockMvcBuilders.standaloneSetup(controller).build();
    }

    @Test
    void shouldReturnProductList() throws Exception {
        when(productService.getAllProducts()).thenReturn(List.of(
                new ProductListDto("1", "Acer", "Iconia", 170.0, "img.jpg")
        ));

        mockMvc.perform(get("/api/product"))
                .andExpect(status().isOk())
                .andExpect(content().contentType(MediaType.APPLICATION_JSON))
                .andExpect(jsonPath("$[0].brand").value("Acer"))
                .andExpect(jsonPath("$[0].model").value("Iconia"));
    }

    @Test
    void shouldReturnProductDetail() throws Exception {
        when(productService.getProductById("1")).thenReturn(
                new ProductDetailDto(
                        "1", "Acer", "Iconia", 170.0, "img.jpg",
                        "CPU", "2 GB", "Android", "7.0", "3400", "2 cams", "191x101x9.4", "260",
                        List.of(new ProductOption("2000", "16 GB")),
                        List.of(new ProductOption("1000", "Black"))
                )
        );

        mockMvc.perform(get("/api/product/1"))
                .andExpect(status().isOk())
                .andExpect(jsonPath("$.id").value("1"))
                .andExpect(jsonPath("$.brand").value("Acer"));
    }
}