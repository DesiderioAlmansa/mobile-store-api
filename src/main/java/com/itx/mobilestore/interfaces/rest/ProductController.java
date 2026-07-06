package com.itx.mobilestore.interfaces.rest;

import com.itx.mobilestore.application.ProductService;
import com.itx.mobilestore.application.dto.ProductDetailDto;
import com.itx.mobilestore.application.dto.ProductListDto;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/product")
@Tag(name = "Products", description = "Operaciones sobre productos")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @GetMapping
    @Operation(summary = "Obtener el listado de productos")
    public List<ProductListDto> getProducts() {
        return productService.getAllProducts();
    }

    @GetMapping("/{id}")
    @Operation(summary = "Obtener el detalle de un producto")
    public ProductDetailDto getProduct(@PathVariable String id) {
        return productService.getProductById(id);
    }
}