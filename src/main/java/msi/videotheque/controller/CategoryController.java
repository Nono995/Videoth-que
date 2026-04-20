package msi.videotheque.controller;

import lombok.RequiredArgsConstructor;
import msi.videotheque.model.Category;
import msi.videotheque.service.CategoryService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

// Contrôleur REST pour la gestion des catégories
@RestController
@RequestMapping("/api/categories")
@RequiredArgsConstructor
public class CategoryController {
    private final CategoryService categoryService;

    // Récupère la liste de toutes les catégories (optionnellement filtrée par nom via 'search')
    @GetMapping
    public ResponseEntity<List<Category>> getCategories(@RequestParam(required = false) String search) {
        List<Category> categories = categoryService.findAll(search != null ? search : "");
        return ResponseEntity.ok(categories);
    }

    // Récupère une catégorie spécifique par son ID
    @GetMapping("/{id}")
    public ResponseEntity<Category> getCategoryById(@PathVariable Long id) {
        Optional<Category> categoryOpt = categoryService.findById(id);
        return categoryOpt.map(ResponseEntity::ok).orElse(ResponseEntity.notFound().build());
    }

    // Crée une nouvelle catégorie
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public Category createCategory(@RequestBody Category category) {
        return categoryService.insert(category);
    }

    // Met à jour une catégorie existante
    @PutMapping("/{id}")
    public ResponseEntity<Category> updateCategory(@PathVariable Long id, @RequestBody Category category) {
        Category updated = categoryService.update(id, category);
        if (updated == null) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.ok(updated);
    }

    // Supprime une catégorie par son ID
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        Optional<Category> categoryOpt = categoryService.findById(id);
        if (categoryOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        categoryService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
