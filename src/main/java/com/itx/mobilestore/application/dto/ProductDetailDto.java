package com.itx.mobilestore.application.dto;

import com.itx.mobilestore.domain.model.ProductOption;
import java.util.List;

public record ProductDetailDto(
        String id, String brand, String model, double price, String imageUrl,
        String cpu, String ram, String os, String displayResolution,
        String battery, String cameras, String dimensions, String weight,
        List<ProductOption> storageOptions, List<ProductOption> colorOptions
) {}