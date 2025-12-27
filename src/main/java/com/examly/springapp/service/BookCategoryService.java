package com.examly.springapp.service;

import java.util.List;
import com.examly.springapp.model.BookCategory;

public interface BookCategoryService {

    BookCategory addBookCategory(BookCategory category);

    List<BookCategory> getAllBookCategories();

    BookCategory getBookCategoryById(Long id);

    BookCategory updateBookCategory(Long id, BookCategory category);
}
