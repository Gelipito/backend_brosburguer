package com.example.demo.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "products")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Product {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false)
    private Float sellingPrice;

    @OneToMany(mappedBy = "product")
    private List<ProductIngredient> ingredients = new ArrayList<>();

    @OneToMany(mappedBy = "product")
    private List<SaleItem> saleItems = new ArrayList<>();
}