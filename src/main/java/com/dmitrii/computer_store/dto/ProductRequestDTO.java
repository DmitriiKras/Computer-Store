package com.dmitrii.computer_store.dto;

import com.dmitrii.computer_store.enums.ProductType;

import java.math.BigDecimal;

public record ProductRequestDTO(

        ProductType type,

        String serialNumber,
        String manufacturer,
        BigDecimal price,
        Integer quantity,

        String formFactor,
        Double diagonal,
        Integer capacity,
        String laptopSize
) {}