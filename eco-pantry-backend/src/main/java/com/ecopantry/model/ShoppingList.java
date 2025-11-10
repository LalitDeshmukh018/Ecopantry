package com.ecopantry.model;

import jakarta.persistence.*;
import lombok.*;
import java.time.LocalDate;
import java.util.List;

@Entity
@Table(name = "shopping_lists")
@Data
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ShoppingList {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;  // Changed from String to Long for SQL database compatibility

    @Column(nullable = false)
    private String userId;

    @Column(nullable = false)
    private String name;

    // Store list of items in a separate table
    @ElementCollection(fetch = FetchType.EAGER)
    @CollectionTable(
        name = "shopping_list_items",
        joinColumns = @JoinColumn(name = "shopping_list_id")
    )
    @Column(name = "item")
    private List<String> items;

    @Column(nullable = false)
    private LocalDate createdDate;

    @Column(nullable = false)
    private boolean completed;
}
