package com.example.recipebook.controller;

import com.example.recipebook.model.Recipe;
import com.example.recipebook.service.RecipeService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.validation.BindingResult;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

@Controller
@RequestMapping("/recipes")
public class RecipeController {

    private final RecipeService recipeService;

    @Autowired
    public RecipeController(RecipeService recipeService) {
        this.recipeService = recipeService;
    }

    @GetMapping
    public String listRecipes(Model model) {
        model.addAttribute("recipes", recipeService.getAllRecipes());
        return "list";
    }

    @GetMapping("/add")
    public String showAddForm(Recipe recipe) {
        return "add";
    }

    @PostMapping("/add")
    public String addRecipe(@Valid Recipe recipe, BindingResult result,
                            @RequestParam("imageFile") MultipartFile imageFile) {
        if (result.hasErrors()) {
            return "add";
        }

        recipeService.saveRecipe(recipe, imageFile);
        return "redirect:/recipes";
    }

    @GetMapping("/edit/{id}")
    public String showEditForm(@PathVariable("id") Long id, Model model) {
        Recipe recipe = recipeService.getRecipeById(id)
                .orElseThrow(() -> new IllegalArgumentException("Invalid recipe Id:" + id));
        model.addAttribute("recipe", recipe);
        return "edit";
    }

    @PostMapping("/update/{id}")
    public String updateRecipe(@PathVariable("id") Long id, @Valid Recipe recipe,
                               BindingResult result, @RequestParam("imageFile") MultipartFile imageFile) {
        if (result.hasErrors()) {
            recipe.setId(id);
            return "edit";
        }

        recipeService.saveRecipe(recipe, imageFile);
        return "redirect:/recipes";
    }

    @GetMapping("/delete/{id}")
    public String deleteRecipe(@PathVariable("id") Long id) {
        recipeService.deleteRecipe(id);
        return "redirect:/recipes";
    }
}