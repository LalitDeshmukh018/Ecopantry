package com.ecopantry.repository;

import com.ecopantry.model.PantryItem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.time.LocalDate;
import java.util.List;

public interface PantryRepository extends JpaRepository<PantryItem, Long> {

    // Fetch all pantry items for a specific user
    List<PantryItem> findByUserId(String userId);

    // Fetch items that are expiring soon or already expired
    @Query("SELECT p FROM PantryItem p WHERE p.userId = :userId AND p.expiryDate <= :date")
    List<PantryItem> findExpiringItems(@Param("userId") String userId, @Param("date") LocalDate date);
}
