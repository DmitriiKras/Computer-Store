package com.dmitrii.computer_store.repository;

import com.dmitrii.computer_store.entity.Monitor;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MonitorRepository
        extends JpaRepository<Monitor, Long> {

}