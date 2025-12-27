package com.examly.springapp.controller;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/book-categories")
public class BookCategoryController {

    @Autowired
    private BookCategoryRepo bookCategoryRepo;

    @PostMapping
    public ResponseEntity<BookCategory> createCategory(@RequestBody BookCategory category) {
        BookCategory saved = bookCategoryRepo.save(category);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }
    @GetMapping
    public ResponseEntity<List<BookCategory>> getAllCategories() {
        List<BookCategory> categories = bookCategoryRepo.findAll();
        if (categories.isEmpty()) {
            return ResponseEntity.noContent().build();
        }
        return ResponseEntity.ok(categories);
    }
    @GetMapping("/{id}")
    public ResponseEntity<?> getCategoryById(@PathVariable Long id) {
        Optional<BookCategory> category = bookCategoryRepo.findById(id);

        if (category.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("Book category not found");
        }

        return ResponseEntity.ok(category.get());
    }
    @PutMapping("/{id}")
    public ResponseEntity<BookCategory> updateCategory(
            @PathVariable Long id,
            @RequestBody BookCategory updated) {

        Optional<BookCategory> existingOpt = bookCategoryRepo.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        BookCategory existing = existingOpt.get();
        existing.setCategoryName(updated.getCategoryName());
        return ResponseEntity.ok(bookCategoryRepo.save(existing));
    }
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {
        if (!bookCategoryRepo.existsById(id)) {
            return ResponseEntity.notFound().build();
        }
        bookCategoryRepo.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    @GetMapping("/page/{page}/{size}")
    public ResponseEntity<Page<BookCategory>> getBookCategoriesWithPagination(
            @PathVariable int page,
            @PathVariable int size) {

        Pageable pageable = PageRequest.of(page, size);
        Page<BookCategory> result = bookCategoryRepo.findAll(pageable);

        return ResponseEntity.ok(result);
    }
}

