package com.Aderonke.libraryCatalog.controllers;

import com.Aderonke.libraryCatalog.dtos.responses.CreateCategoryResponse;
import com.Aderonke.libraryCatalog.services.CategoryService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
public class CategoryController {

    @Autowired
    CategoryService categoryService;

    @PostMapping("/create-category/{categoryName}")
    public ResponseEntity<CreateCategoryResponse> createCategory(@PathVariable String categoryName) {
        CreateCategoryResponse response = categoryService.createCategory(categoryName);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }

   /* @GetMapping("/find-category/{id}")
    public ResponseEntity<FindCategoryResponse> findCategory(@PathVariable UUID id) {
        FindCategoryResponse response = categoryService.findById(id);

        if (response == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/find-category-by-name")
    public ResponseEntity<FindCategoryResponse> findCategoryByName(@RequestParam String categoryName) {
        FindCategoryResponse response = categoryService.findByCategoryName(categoryName);

        if (response == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(null);
        }
        return ResponseEntity.ok(response);
    }

    @GetMapping("/find-category-by-genre")
    public ResponseEntity<List<FindCategoryResponse>> findCategoryByGenre(@RequestParam String genre) {
        List<FindCategoryResponse> responses = categoryService.findByGenre(genre);
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/find-all")
    public ResponseEntity<List<FindCategoryResponse>> findAll() {
        List<FindCategoryResponse> responses = categoryService.findAll();
        return ResponseEntity.ok(responses);
    }*/
}