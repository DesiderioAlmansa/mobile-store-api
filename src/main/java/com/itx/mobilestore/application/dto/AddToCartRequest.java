package com.itx.mobilestore.application.dto;
import jakarta.validation.constraints.NotBlank;

public record AddToCartRequest(
        @NotBlank String id,
        @NotBlank String colorCode,
        @NotBlank String storageCode
) {}