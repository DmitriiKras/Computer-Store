package com.dmitrii.computer_store.repository;

import com.dmitrii.computer_store.entity.DesktopComputer;
import org.springframework.data.jpa.repository.JpaRepository;

public interface DesktopComputerRepository
        extends JpaRepository<DesktopComputer, Long> {

}