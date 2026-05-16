package com.dmitrii.computer_store.service.factory;

import com.dmitrii.computer_store.dto.ProductRequestDTO;
import com.dmitrii.computer_store.entity.*;
import com.dmitrii.computer_store.enums.FormFactor;
import com.dmitrii.computer_store.enums.LaptopSize;

public class ProductFactory {

    public static Product create(ProductRequestDTO dto) {

        Product product = switch (dto.type()) {

            case LAPTOP -> {
                Laptop laptop = new Laptop();
                laptop.setSize(LaptopSize.valueOf(dto.laptopSize()));
                yield laptop;
            }

            case MONITOR -> {
                Monitor monitor = new Monitor();
                monitor.setDiagonal(dto.diagonal());
                yield monitor;
            }

            case DESKTOP -> {
                DesktopComputer desktop = new DesktopComputer();
                desktop.setFormFactor(FormFactor.valueOf(dto.formFactor()));
                yield desktop;
            }

            case HARD_DRIVE -> {
                HardDrive hd = new HardDrive();
                hd.setCapacity(dto.capacity());
                yield hd;
            }
        };

        product.setSerialNumber(dto.serialNumber());
        product.setManufacturer(dto.manufacturer());
        product.setPrice(dto.price());
        product.setQuantity(dto.quantity());

        return product;
    }

    public static void updateSubtype(Product product, ProductRequestDTO dto) {

        switch (dto.type()) {

            case LAPTOP -> ((Laptop) product)
                    .setSize(LaptopSize.valueOf(dto.laptopSize()));

            case MONITOR -> ((Monitor) product)
                    .setDiagonal(dto.diagonal());

            case DESKTOP -> ((DesktopComputer) product)
                    .setFormFactor(FormFactor.valueOf(dto.formFactor()));

            case HARD_DRIVE -> ((HardDrive) product)
                    .setCapacity(dto.capacity());
        }
    }
}