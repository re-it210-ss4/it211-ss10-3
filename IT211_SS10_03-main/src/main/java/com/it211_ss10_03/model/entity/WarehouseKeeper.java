package com.it211_ss10_03.model.entity;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class WarehouseKeeper {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String fullName;
    private String staffCode;
}
