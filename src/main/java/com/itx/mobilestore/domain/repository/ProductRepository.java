package com.itx.mobilestore.domain.repository;

import com.itx.mobilestore.domain.model.Product;
import java.util.List;
import java.util.Optional;

public interface ProductRepository {
    List<Product> findAll();
    Optional<Product> findById(String id);
}