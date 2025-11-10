package com.ecopantry.controller;

import com.ecopantry.model.ShoppingList;
import com.ecopantry.service.ShoppingService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/shopping")
@RequiredArgsConstructor
public class ShoppingController {

    private final ShoppingService shoppingService;

    // ✅ Get all shopping lists for the logged-in user
    @GetMapping
    public ResponseEntity<List<ShoppingList>> getShoppingLists(@AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        List<ShoppingList> lists = shoppingService.getShoppingLists(userEmail);
        return ResponseEntity.ok(lists);
    }

    // ✅ Add new shopping list
    @PostMapping
    public ResponseEntity<ShoppingList> addShoppingList(
            @RequestBody ShoppingList list,
            @AuthenticationPrincipal UserDetails userDetails) {

        list.setUserId(userDetails.getUsername());
        ShoppingList savedList = shoppingService.addShoppingList(list);
        return ResponseEntity.ok(savedList);
    }

    // ✅ Update shopping list by ID
    @PutMapping("/{id}")
    public ResponseEntity<ShoppingList> updateShoppingList(
            @PathVariable Long id,
            @RequestBody ShoppingList updatedList,
            @AuthenticationPrincipal UserDetails userDetails) {

        updatedList.setUserId(userDetails.getUsername());
        ShoppingList savedList = shoppingService.updateShoppingList(id, updatedList);
        return ResponseEntity.ok(savedList);
    }

    // ✅ Delete shopping list by ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteShoppingList(@PathVariable Long id) {
        shoppingService.deleteShoppingList(id);
        return ResponseEntity.noContent().build();
    }
}
