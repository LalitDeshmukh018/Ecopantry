package com.ecopantry.service;

import com.ecopantry.model.ShoppingList;
import com.ecopantry.repository.ShoppingRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ShoppingService {

    private final ShoppingRepository shoppingRepository;

    // ✅ Get all shopping lists for a user
    public List<ShoppingList> getShoppingLists(String userId) {
        return shoppingRepository.findByUserId(userId);
    }

    // ✅ Add a new shopping list
    public ShoppingList addShoppingList(ShoppingList list) {
        list.setCreatedDate(LocalDate.now());
        return shoppingRepository.save(list);
    }

    // ✅ Update existing shopping list
    public ShoppingList updateShoppingList(Long id, ShoppingList updatedList) {
        ShoppingList existing = shoppingRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Shopping list not found with id: " + id));

        existing.setName(updatedList.getName());
        existing.setItems(updatedList.getItems());
        existing.setCompleted(updatedList.isCompleted());

        return shoppingRepository.save(existing);
    }

    // ✅ Delete shopping list
    public void deleteShoppingList(Long id) {
        shoppingRepository.deleteById(id);
    }
}
