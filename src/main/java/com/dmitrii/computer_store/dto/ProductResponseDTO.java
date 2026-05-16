package com.dmitrii.computer_store.dto;

import java.math.BigDecimal;

public record ProductResponseDTO(
        Long id,
        String serialNumber,
        String manufacturer,
        BigDecimal price,
        Integer quantity
) {}