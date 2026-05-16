package com.dmitrii.computer_store.entity;

import jakarta.persistence.Entity;
import jakarta.validation.constraints.Positive;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class Monitor extends Product {

    @Positive
    private Double diagonal;

}