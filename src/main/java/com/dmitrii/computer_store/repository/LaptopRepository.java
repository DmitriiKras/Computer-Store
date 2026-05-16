package com.dmitrii.computer_store.repository;

import com.dmitrii.computer_store.entity.Laptop;
import org.springframework.data.jpa.repository.JpaRepository;

public interface LaptopRepository
        extends JpaRepository<Laptop, Long> {

}