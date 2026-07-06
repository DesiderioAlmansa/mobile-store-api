package com.itx.mobilestore.application;


import com.itx.mobilestore.application.dto.ProductDetailDto;
import com.itx.mobilestore.application.dto.ProductListDto;
import com.itx.mobilestore.domain.exception.ProductNotFoundException;
import com.itx.mobilestore.domain.model.Product;
import com.itx.mobilestore.domain.repository.ProductRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProductService {

    private final ProductRepository productRepository;

    public ProductService(ProductRepository productRepository) {
        this.productRepository = productRepository;
    }

    public List<ProductListDto> getAllProducts() {
        return productRepository.findAll().stream()
                .map(p -> new ProductListDto(p.getId(), p.getBrand(), p.getModel(), p.getPrice(), p.getImageUrl()))
                .toList();
    }

    public ProductDetailDto getProductById(String id) {
        Product p = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));
        return new ProductDetailDto(p.getId(), p.getBrand(), p.getModel(), p.getPrice(), p.getImageUrl(),
                p.getCpu(), p.getRam(), p.getOs(), p.getDisplayResolution(), p.getBattery(),
                p.getCameras(), p.getDimensions(), p.getWeight(), p.getStorageOptions(), p.getColorOptions());
    }
}