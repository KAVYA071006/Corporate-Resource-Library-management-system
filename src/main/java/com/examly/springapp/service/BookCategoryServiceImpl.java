package com.examly.springapp.service;

import java.util.List;

import org.springframework.stereotype.Service;

import com.examly.springapp.model.BookCategory;
import com.examly.springapp.repository.BookCategoryRepo;

@Service
public class BookCategoryServiceImpl implements BookCategoryService {

    private final BookCategoryRepo repo;

    public BookCategoryServiceImpl(BookCategoryRepo repo) {
        this.repo = repo;
    }

    @Override
    public BookCategory addBookCategory(BookCategory category) {
        return repo.save(category);
    }

    @Override
    public List<BookCategory> getAllBookCategories() {
        return repo.findAll();
    }

    @Override
    public BookCategory getBookCategoryById(Long id) {
        return repo.findById(id).orElse(null);
    }

    @Override
    public BookCategory updateBookCategory(Long id, BookCategory category) {
        BookCategory existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setCategoryName(category.getCategoryName());
            return repo.save(existing);
        }
        return null;
    }
}
