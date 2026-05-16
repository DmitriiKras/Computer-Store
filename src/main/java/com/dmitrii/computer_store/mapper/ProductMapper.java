package com.dmitrii.computer_store.mapper;

import com.dmitrii.computer_store.dto.ProductResponseDTO;
import com.dmitrii.computer_store.entity.Product;

public class ProductMapper {

    public static ProductResponseDTO toDto(Product product) {
        return new ProductResponseDTO(
                product.getId(),
                product.getSerialNumber(),
                product.getManufacturer(),
                product.getPrice(),
                product.getQuantity()
        );
    }

    public static void updateBaseFields(Product product,
                                        String serialNumber,
                                        String manufacturer,
                                        java.math.BigDecimal price,
                                        Integer quantity) {
        product.setSerialNumber(serialNumber);
        product.setManufacturer(manufacturer);
        product.setPrice(price);
        product.setQuantity(quantity);
    }
}