package com.example.recipebook;

import com.example.recipebook.controller.RecipeController;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class RecipeBookApplicationTests {

    @Autowired
    private RecipeController recipeController;

    @Test
    void contextLoads() {
        // Basic test to verify context loads
    }

    @Test
    void controllerInitialized() {
        // Verify controller is initialized
        assertThat(recipeController).isNotNull();
    }

    @Test
    void testMainMethod() {
        // Test that the main application starts
        RecipeBookApplication.main(new String[] {});
    }
}