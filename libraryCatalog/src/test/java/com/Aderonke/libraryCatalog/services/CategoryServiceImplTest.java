package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.data.models.Category;
import com.Aderonke.libraryCatalog.data.repositories.BookRepository;
import com.Aderonke.libraryCatalog.data.repositories.CategoryRepository;
import com.Aderonke.libraryCatalog.dtos.responses.CreateCategoryResponse;
import com.Aderonke.libraryCatalog.exceptions.CategoryException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class CategoryServiceImplTest {

    @Autowired
    private CategoryService categoryService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private BookRepository bookRepository;

    @BeforeEach
    public void setUp() {
        bookRepository.deleteAll();
        categoryRepository.deleteAll();
    }

    @Test
    public void testThatCreateCategory() {
        String categoryName = "Romance";
        CreateCategoryResponse response = categoryService.createCategory(categoryName);
        Category category = categoryRepository.findByCategoryName(categoryName.toUpperCase()).orElseThrow();

        assertEquals(category.getCategoryName(), response.getCategoryName());
        assertEquals(category.getId(), response.getId());
    }

    @Test
    public void testThatCreateCategoryWithTheSameNameThrowsException() {
        String categoryName = "Romance";
        categoryService.createCategory(categoryName);
        assertThrows(CategoryException.class, () -> categoryService.createCategory(categoryName));
    }
}