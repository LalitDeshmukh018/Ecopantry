package com.ecopantry.controller;

import com.ecopantry.model.PantryItem;
import com.ecopantry.service.PantryService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/pantry")
@RequiredArgsConstructor
public class PantryController {

    private final PantryService pantryService;

    @GetMapping
    public ResponseEntity<List<PantryItem>> getPantryItems(@AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        List<PantryItem> items = pantryService.getPantryItems(userEmail);
        return ResponseEntity.ok(items);
    }

    @PostMapping
    public ResponseEntity<PantryItem> addPantryItem(
            @RequestBody PantryItem item,
            @AuthenticationPrincipal UserDetails userDetails) {

        String userEmail = userDetails.getUsername();
        item.setUserId(userEmail);
        PantryItem savedItem = pantryService.addPantryItem(item);
        return ResponseEntity.ok(savedItem);
    }

    // ✅ Update existing pantry item
    @PutMapping("/{id}")
    public ResponseEntity<PantryItem> updatePantryItem(
            @PathVariable Long id,
            @RequestBody PantryItem updatedItem,
            @AuthenticationPrincipal UserDetails userDetails) {

        String userEmail = userDetails.getUsername();
        updatedItem.setUserId(userEmail);
        PantryItem savedItem = pantryService.updatePantryItem(id, updatedItem);
        return ResponseEntity.ok(savedItem);
    }

    // ✅ Delete pantry item
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deletePantryItem(@PathVariable Long id) {
        pantryService.deletePantryItem(id);
        return ResponseEntity.noContent().build();
    }

    // ✅ Get expiring items (within 3 days)
    @GetMapping("/expiring")
    public ResponseEntity<List<PantryItem>> getExpiringItems(@AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        List<PantryItem> expiringItems = pantryService.getExpiringItems(userEmail);
        return ResponseEntity.ok(expiringItems);
    }
}
