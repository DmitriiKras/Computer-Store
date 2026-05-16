package com.dmitrii.computer_store.repository;

import com.dmitrii.computer_store.entity.HardDrive;
import org.springframework.data.jpa.repository.JpaRepository;

public interface HardDriveRepository
        extends JpaRepository<HardDrive, Long> {

}