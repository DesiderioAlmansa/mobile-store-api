package com.itx.mobilestore.infrastructure.repository;
import com.itx.mobilestore.domain.model.Product;
import com.itx.mobilestore.domain.model.ProductOption;
import com.itx.mobilestore.domain.repository.ProductRepository;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public class InMemoryProductRepository implements ProductRepository {

    private final List<Product> products = List.of(
            new Product("1", "Apple", "iPhone 17", 999.0, "https://example.com/iphone-17.png",
                    "A19", "8GB", "iOS 26", "6.3 inch", "3692mAh", "Dual, 48MP+48MP",
                    "149.6 x 71.5 x 8 mm", "177 g",
                    List.of(new ProductOption("128GB", "128 GB"), new ProductOption("256GB", "256 GB")),
                    List.of(new ProductOption("black", "Negro"), new ProductOption("blue", "Azul"))),
            new Product("2", "Samsung", "Galaxy S22", 849.0, "https://example.com/s22.png",
                    "Exynos 2200", "8GB", "Android 12", "6.1 inch", "3700mAh", "Triple 50MP",
                    "146 x 70.6 x 7.6 mm", "167g",
                    List.of(new ProductOption("128GB", "128 GB")),
                    List.of(new ProductOption("white", "Blanco")))
    );

    @Override
    public List<Product> findAll() { return products; }

    @Override
    public Optional<Product> findById(String id) {
        return products.stream().filter(p -> p.getId().equals(id)).findFirst();
    }
}