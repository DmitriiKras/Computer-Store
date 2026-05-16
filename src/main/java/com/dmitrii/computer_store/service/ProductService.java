package com.dmitrii.computer_store.service;

import com.dmitrii.computer_store.dto.ProductRequestDTO;
import com.dmitrii.computer_store.dto.ProductResponseDTO;
import com.dmitrii.computer_store.entity.Product;
import com.dmitrii.computer_store.exception.ProductNotFoundException;
import com.dmitrii.computer_store.mapper.ProductMapper;
import com.dmitrii.computer_store.repository.ProductRepository;
import com.dmitrii.computer_store.service.factory.ProductFactory;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class ProductService {

    private final ProductRepository productRepository;

    public ProductResponseDTO create(ProductRequestDTO dto) {

        Product product = ProductFactory.create(dto);

        return ProductMapper.toDto(productRepository.save(product));
    }

    public ProductResponseDTO update(Long id, ProductRequestDTO dto) {

        Product existing = productRepository.findById(id)
                .orElseThrow(() -> new ProductNotFoundException(id));

        ProductMapper.updateBaseFields(
                existing,
                dto.serialNumber(),
                dto.manufacturer(),
                dto.price(),
                dto.quantity()
        );

        ProductFactory.updateSubtype(existing, dto);

        return ProductMapper.toDto(productRepository.save(existing));
    }

    public ProductResponseDTO getById(Long id) {
        return productRepository.findById(id)
                .map(ProductMapper::toDto)
                .orElseThrow(() -> new ProductNotFoundException(id));
    }

    public List<ProductResponseDTO> getAll(String type) {

        List<Product> products = productRepository.findAll();

        if (type == null) {
            return products.stream()
                    .map(ProductMapper::toDto)
                    .toList();
        }

        return products.stream()
                .filter(p -> p.getClass().getSimpleName().equalsIgnoreCase(type))
                .map(ProductMapper::toDto)
                .toList();
    }
}