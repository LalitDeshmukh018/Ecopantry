package com.ecopantry.service;

import com.ecopantry.model.PantryItem;
import com.ecopantry.repository.PantryRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
public class PantryService {

    @Autowired
    private PantryRepository pantryRepository;

    // ✅ Get all pantry items for a user
    public List<PantryItem> getPantryItems(String userId) {
        return pantryRepository.findByUserId(userId);
    }

    // ✅ Add new pantry item
    public PantryItem addPantryItem(PantryItem item) {
        item.setAddedDate(LocalDate.now());
        return pantryRepository.save(item);
    }

    // ✅ Update pantry item (fetch before updating)
    public PantryItem updatePantryItem(Long id, PantryItem updatedItem) {
        PantryItem existingItem = pantryRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Pantry item not found with id: " + id));

        existingItem.setItemName(updatedItem.getItemName());
        existingItem.setQuantity(updatedItem.getQuantity());
        existingItem.setCategory(updatedItem.getCategory());
        existingItem.setExpiryDate(updatedItem.getExpiryDate());

        return pantryRepository.save(existingItem);
    }

    // ✅ Delete pantry item
    public void deletePantryItem(Long id) {
        pantryRepository.deleteById(id);
    }

    // ✅ Get expiring items (within next 3 days)
    public List<PantryItem> getExpiringItems(String userId) {
        LocalDate threeDaysFromNow = LocalDate.now().plusDays(3);
        return pantryRepository.findExpiringItems(userId, threeDaysFromNow);
    }
}
