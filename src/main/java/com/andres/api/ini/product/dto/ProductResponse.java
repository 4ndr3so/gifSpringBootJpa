package com.andres.api.ini.product.dto;

import java.math.BigDecimal;

public record ProductResponse(
        Long id,
        String name,
        double price
) {}