package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.data.models.Author;
import com.Aderonke.libraryCatalog.data.models.Book;
import com.Aderonke.libraryCatalog.data.models.Category;
import com.Aderonke.libraryCatalog.data.repositories.AuthorRepository;
import com.Aderonke.libraryCatalog.data.repositories.BookRepository;
import com.Aderonke.libraryCatalog.data.repositories.CategoryRepository;
import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.responses.BookResponse;
import com.Aderonke.libraryCatalog.exceptions.BookException;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.UUID;

import static org.junit.jupiter.api.Assertions.*;

@SpringBootTest
@Transactional
public class BookServiceImplTest {
    @Autowired
    private BookRepository bookRepository;

    @Autowired
    private BookService bookService;

    @Autowired
    private AuthorRepository authorRepository;

    @Autowired
    private AuthorService authorService;

    @Autowired
    private CategoryRepository categoryRepository;

    @Autowired
    private CategoryService categoryService;


    @Test
    public void testCreateBook() {
        String name = "Aderonke Adeniyi";
        authorService.createAuthor(name);
        Author author = authorRepository.findByName(name).get();

        String categoryName = "Horror";
        categoryService.createCategory(categoryName);
        Category category = categoryRepository.findByCategoryName("HORROR").get();

        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("Psychology of The Mind");
        request.setYear(2018);
        request.setAuthorId(author.getId());
        request.setCategoryId(category.getId());

        BookResponse response = bookService.createBook(request);
        Book book = bookRepository.findByTitle(request.getTitle()).get();
        assertEquals(book.getId(), response.getId());
        assertEquals(book.getTitle(), response.getTitle());
        assertEquals(book.getYear(), response.getYear());
        assertEquals(book.getAuthor().getName(), response.getAuthorName());
        assertEquals(book.getCategory().getCategoryName(), response.getCategoryName());
    }

    @Test
    public void testGetBookById() {

        String name = "Aderonke Adeniyi";
        authorService.createAuthor(name);
        Author author = authorRepository.findByName(name).get();

        String categoryName = "Horror";
        categoryService.createCategory(categoryName);
        Category category = categoryRepository.findByCategoryName("HORROR").get();

        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("Psychology of The Mind");
        request.setYear(2018);
        request.setAuthorId(author.getId());
        request.setCategoryId(category.getId());

        bookService.createBook(request);

        Book book = bookRepository.findByTitle("Psychology of The Mind").get();

        BookResponse response = bookService.getBookById(book.getId());

        assertNotNull(response);
        assertEquals(book.getId(), response.getId());
        assertEquals("Psychology of The Mind", response.getTitle());
        assertEquals(2018, response.getYear());
        assertEquals("Aderonke Adeniyi", response.getAuthorName());
        assertEquals("HORROR", response.getCategoryName());
    }

    @Test
    public void testGetBooksByAuthorId() {

        String name = "Aderonke Adeniyi";
        authorService.createAuthor(name);
        Author author = authorRepository.findByName(name).get();

        String categoryName = "Horror";
        categoryService.createCategory(categoryName);
        Category category = categoryRepository.findByCategoryName("HORROR").orElseThrow();

        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("Psychology of The Mind");
        request.setYear(2018);
        request.setAuthorId(author.getId());
        request.setCategoryId(category.getId());

        bookService.createBook(request);

        CreateBookRequest request2 = new CreateBookRequest();
        request2.setTitle("Understanding Human Behaviour");
        request2.setYear(2020);
        request2.setAuthorId(author.getId());
        request2.setCategoryId(category.getId());

        bookService.createBook(request2);

        List<BookResponse> responses = bookService.getBooksByAuthorId(author.getId());

        assertEquals(2, responses.size());
        assertEquals("Psychology of The Mind", responses.get(0).getTitle());
        assertEquals("Understanding Human Behaviour", responses.get(1).getTitle());
    }

    @Test
    public void testGetBooksByCategoryId() {

        String name = "Aderonke Adeniyi";
        authorService.createAuthor(name);
        Author author = authorRepository.findByName(name).get();

        String categoryName = "Horror";
        categoryService.createCategory(categoryName);
        Category category = categoryRepository.findByCategoryName("HORROR").orElseThrow();

        CreateBookRequest request = new CreateBookRequest();
        request.setTitle("Psychology of The Mind");
        request.setYear(2018);
        request.setAuthorId(author.getId());
        request.setCategoryId(category.getId());

        bookService.createBook(request);

        CreateBookRequest request2 = new CreateBookRequest();
        request2.setTitle("Understanding Human Behaviour");
        request2.setYear(2020);
        request2.setAuthorId(author.getId());
        request2.setCategoryId(category.getId());

        bookService.createBook(request2);

        List<BookResponse> responses = bookService.getBooksByCategoryId(category.getId());

        assertEquals(2, responses.size());
        assertEquals("Psychology of The Mind", responses.get(0).getTitle());
        assertEquals("Understanding Human Behaviour", responses.get(1).getTitle());
    }

    @Test
    public void testGetBookByIdWhenBookDoesNotExist() {

        UUID id = UUID.randomUUID();

        BookException exception = assertThrows(BookException.class, () -> bookService.getBookById(id));

        assertEquals("Book not found", exception.getMessage());
    }
}