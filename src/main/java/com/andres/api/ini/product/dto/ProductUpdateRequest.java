package com.andres.api.ini.product.dto;
import java.math.BigDecimal;
import jakarta.validation.constraints.DecimalMin;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;

public record ProductUpdateRequest(
        @NotBlank String name,
        @NotNull @DecimalMin(value = "0.00") BigDecimal price
) {}