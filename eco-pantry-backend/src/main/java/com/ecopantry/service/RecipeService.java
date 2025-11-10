package com.ecopantry.service;

import com.ecopantry.model.PantryItem;
import com.ecopantry.model.Recipe;
import com.ecopantry.repository.PantryRepository;
import com.ecopantry.repository.RecipeRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RecipeService {

    private final RecipeRepository recipeRepository;
    private final PantryRepository pantryRepository;

    // ✅ Get all recipes
    public List<Recipe> getAllRecipes() {
        return recipeRepository.findAll();
    }

    // ✅ Get a single recipe by ID
    public Recipe getRecipeById(Long id) {
        return recipeRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Recipe not found with id: " + id));
    }

    // ✅ Add or create a new recipe
    public Recipe addRecipe(Recipe recipe) {
        return recipeRepository.save(recipe);
    }

    // ✅ Suggest recipes based on user's available ingredients
    public List<Recipe> suggestRecipes(String userId) {
        // Fetch all pantry items for the user
        List<PantryItem> pantryItems = pantryRepository.findByUserId(userId);

        // Extract ingredient names as lowercase for better matching
        Set<String> availableIngredients = pantryItems.stream()
                .map(item -> item.getItemName().toLowerCase().trim())
                .collect(Collectors.toSet());

        // Find recipes where all required ingredients exist in user's pantry
        List<Recipe> suggestedRecipes = recipeRepository.findAll().stream()
                .filter(recipe -> {
                    List<String> ingredients = recipe.getIngredients().stream()
                            .map(String::toLowerCase)
                            .map(String::trim)
                            .collect(Collectors.toList());
                    return availableIngredients.containsAll(ingredients);
                })
                .collect(Collectors.toList());

        return suggestedRecipes;
    }
}
