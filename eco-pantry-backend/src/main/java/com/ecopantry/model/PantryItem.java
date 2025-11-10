package com.ecopantry.model;

import jakarta.persistence.*;
import lombok.*;

import java.time.LocalDate;

@Entity
@Table(name = "pantry_items")
@Data                     
@NoArgsConstructor         // Default constructor
@AllArgsConstructor         // All-args constructor
@Builder                    // Optional: lets you use PantryItem.builder() pattern
public class PantryItem {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id; 

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String itemName;

    @Column(nullable = false)
    private int quantity;

    private LocalDate expiryDate;

    private String category;

    @Column(nullable = false)
    private LocalDate addedDate;
}
