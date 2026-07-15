package com.example.demo.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "ingredients")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Ingredient {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Integer stock;

    @Column(nullable = false)
    private Float purchasePrice;

    @Column(nullable = false)
    private LocalDate expirationDate;

    @OneToMany(mappedBy = "ingredient")
    private List<ProductIngredient> products = new ArrayList<>();
}