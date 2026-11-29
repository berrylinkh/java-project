package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.responses.BookResponse;

import java.util.List;
import java.util.UUID;

public interface BookService {

    BookResponse createBook(CreateBookRequest request);

    List<BookResponse> getBooks();

    BookResponse getBookById(UUID id);

    List<BookResponse> getBooksByAuthorId(UUID id);

    List<BookResponse> getBooksByCategoryId(UUID id);

}