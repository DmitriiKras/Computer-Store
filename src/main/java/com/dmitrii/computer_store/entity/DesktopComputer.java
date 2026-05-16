package com.dmitrii.computer_store.entity;

import com.dmitrii.computer_store.enums.FormFactor;
import jakarta.persistence.*;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Getter
@Setter
@NoArgsConstructor
public class DesktopComputer extends Product {

    @Enumerated(EnumType.STRING)
    private FormFactor formFactor;
}