package com.dmitrii.computer_store.controller;

import com.dmitrii.computer_store.dto.ProductRequestDTO;
import com.dmitrii.computer_store.dto.ProductResponseDTO;
import com.dmitrii.computer_store.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/products")
@RequiredArgsConstructor
public class ProductController {

    private final ProductService productService;

    @PostMapping
    public ProductResponseDTO create(@RequestBody ProductRequestDTO dto) {
        return productService.create(dto);
    }

    @PutMapping("/{id}")
    public ProductResponseDTO update(@PathVariable Long id,
                                     @RequestBody ProductRequestDTO dto) {
        return productService.update(id, dto);
    }

    @GetMapping
    public List<ProductResponseDTO> getAll(
            @RequestParam(required = false) String type
    ) {
        return productService.getAll(type);
    }

    @GetMapping("/{id}")
    public ProductResponseDTO getById(@PathVariable Long id) {
        return productService.getById(id);
    }
}