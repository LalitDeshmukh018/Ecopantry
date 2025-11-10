package com.ecopantry.controller;

import com.ecopantry.model.Recipe;
import com.ecopantry.service.RecipeService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.annotation.AuthenticationPrincipal;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/recipes")
@RequiredArgsConstructor
public class RecipeController {

    private final RecipeService recipeService;

    // ✅ Get all recipes (public)
    @GetMapping
    public ResponseEntity<List<Recipe>> getAllRecipes() {
        List<Recipe> recipes = recipeService.getAllRecipes();
        return ResponseEntity.ok(recipes);
    }

    // ✅ Get a recipe by ID (public)
    @GetMapping("/{id}")
    public ResponseEntity<Recipe> getRecipeById(@PathVariable Long id) {
        Recipe recipe = recipeService.getRecipeById(id);
        return ResponseEntity.ok(recipe);
    }

    // ✅ Add a new recipe (secured)
    @PostMapping
    public ResponseEntity<Recipe> addRecipe(
            @RequestBody Recipe recipe,
            @AuthenticationPrincipal UserDetails userDetails) {

        // Optionally, track who created it
        recipe.setCreatedBy(userDetails.getUsername());
        Recipe savedRecipe = recipeService.addRecipe(recipe);
        return ResponseEntity.ok(savedRecipe);
    }

    // ✅ Suggest recipes for the logged-in user (secured)
    @GetMapping("/suggest")
    public ResponseEntity<List<Recipe>> suggestRecipes(@AuthenticationPrincipal UserDetails userDetails) {
        String userEmail = userDetails.getUsername();
        List<Recipe> suggestions = recipeService.suggestRecipes(userEmail);
        return ResponseEntity.ok(suggestions);
    }
}
