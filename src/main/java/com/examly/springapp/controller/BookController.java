package com.examly.springapp.controller;

import com.examly.springapp.model.Book;
import com.examly.springapp.repository.BookRepo;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.*;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;

@RestController
@RequestMapping("/api/books")
public class BookController {

    @Autowired
    private BookRepo bookRepo;

    
    @PostMapping
    public ResponseEntity<Book> addBook(@RequestBody Book book) {
        Book saved = bookRepo.save(book);
        return new ResponseEntity<>(saved, HttpStatus.CREATED);
    }

    
    @GetMapping
    public List<Book> getAllBooks() {
        return bookRepo.findAll();
    }

    
    @GetMapping("/{id}")
    public ResponseEntity<Book> getBookById(@PathVariable Long id) {
        Optional<Book> book = bookRepo.findById(id);
        return book.map(ResponseEntity::ok)
                   .orElse(ResponseEntity.notFound().build());
    }

    
    @PutMapping("/{id}")
    public ResponseEntity<Book> updateBook(
            @PathVariable Long id,
            @RequestBody Book updated) {

        Optional<Book> existingOpt = bookRepo.findById(id);
        if (existingOpt.isEmpty()) {
            return ResponseEntity.notFound().build();
        }

        Book existing = existingOpt.get();
        existing.setTitle(updated.getTitle());
        existing.setAuthor(updated.getAuthor());
        existing.setAvailable(updated.isAvailable());
        existing.setBookCategory(updated.getBookCategory());

        return ResponseEntity.ok(bookRepo.save(existing));
    }
        
    @GetMapping("/category/{categoryName}")
    public List<Book> getBooksByCategoryName(@PathVariable String categoryName) {
        return bookRepo.findByBookCategory_CategoryName(categoryName);
    }

   
    @GetMapping("/title/{title}")
    public ResponseEntity<?> getBooksByTitle(@PathVariable String title) {
        List<Book> books = bookRepo.findByTitle(title);

        if (books.isEmpty()) {
            return ResponseEntity
                    .status(HttpStatus.NOT_FOUND)
                    .body("No book found with title: " + title);
        }

        return ResponseEntity.ok(books);
    }

}
