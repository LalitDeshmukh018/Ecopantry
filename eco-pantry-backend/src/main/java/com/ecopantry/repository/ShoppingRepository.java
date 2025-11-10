package com.ecopantry.repository;

import com.ecopantry.model.ShoppingList;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface ShoppingRepository extends JpaRepository<ShoppingList, Long> {

    // Fetch all shopping lists for a specific user
    List<ShoppingList> findByUserId(String userId);
}
