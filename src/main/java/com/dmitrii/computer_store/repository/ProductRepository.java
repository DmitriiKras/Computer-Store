package com.dmitrii.computer_store.repository;

import com.dmitrii.computer_store.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ProductRepository
        extends JpaRepository<Product, Long> {

}