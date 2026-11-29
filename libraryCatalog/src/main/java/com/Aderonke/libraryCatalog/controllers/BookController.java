package com.Aderonke.libraryCatalog.controllers;

import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.responses.BookResponse;
import com.Aderonke.libraryCatalog.services.BookService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
public class BookController {

    @Autowired
    private BookService bookService;


    @PostMapping("/create-book")
    public ResponseEntity<BookResponse> createBook(@RequestBody CreateBookRequest createBookRequest) {
        BookResponse response = bookService.createBook(createBookRequest);
        return ResponseEntity.status(HttpStatus.CREATED).body(response);
    }
    @GetMapping("/get-books")
    public ResponseEntity <List<BookResponse>> getBooks() {
        List<BookResponse> responses = bookService.getBooks();
        return ResponseEntity.ok(responses);
    }

    @GetMapping("/get-book-by-id/{id}")
    public ResponseEntity<BookResponse> getBookById(@PathVariable UUID id) {
        BookResponse response = bookService.getBookById(id);
        return ResponseEntity.ok(response);
    }

    @GetMapping("/get-book-by-author-id/{id}")
    public ResponseEntity<List<BookResponse>> getBooksByAuthorId(@PathVariable UUID id) {

            List<BookResponse> response = bookService.getBooksByAuthorId(id);
            return ResponseEntity.ok( response);
        }

    @GetMapping("/get-book-by-category-id/{id}")
    public ResponseEntity<?> getBooksByCategoryId(@PathVariable UUID id) {

        List<BookResponse> response = bookService.getBooksByCategoryId(id);
        return ResponseEntity.ok(response);
    }

}
