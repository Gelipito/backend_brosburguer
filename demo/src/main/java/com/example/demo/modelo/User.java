package com.example.demo.modelo;

import jakarta.persistence.*;
import lombok.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "users")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class User {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(unique = true, nullable = false)
    private String cc;

    @Column(nullable = false)
    private String name;

    @OneToMany(mappedBy = "user")
    private List<Sale> sales = new ArrayList<>();
}