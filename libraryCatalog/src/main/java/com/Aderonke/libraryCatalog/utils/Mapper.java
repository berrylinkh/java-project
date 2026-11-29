package com.Aderonke.libraryCatalog.utils;

import com.Aderonke.libraryCatalog.data.models.Author;
import com.Aderonke.libraryCatalog.data.models.Book;
import com.Aderonke.libraryCatalog.data.models.Category;
import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.dtos.responses.CreateAuthorResponse;
import com.Aderonke.libraryCatalog.dtos.responses.BookResponse;
import com.Aderonke.libraryCatalog.dtos.responses.CreateCategoryResponse;


public class Mapper {
    public static Book map(CreateBookRequest request) {
        Book book = new Book();
        book.setTitle(request.getTitle());
        book.setYear(request.getYear());
        return book;
    }
    public static BookResponse map(Book book) {
        BookResponse response = new BookResponse();
        response.setId(book.getId());
        response.setTitle(book.getTitle());
        response.setYear(book.getYear());
        response.setAuthorName(book.getAuthor().getName());
        response.setCategoryName(book.getCategory().getCategoryName());

        return response;
    }
public static CreateAuthorResponse mapToAuthor(Author author) {
        CreateAuthorResponse response = new CreateAuthorResponse();
        response.setId(author.getId());
        response.setName(author.getName());

        return response;
    }

public static CreateCategoryResponse mapToCategory(Category category) {
        CreateCategoryResponse response = new CreateCategoryResponse();
        response.setId(category.getId());
        response.setCategoryName(category.getCategoryName());

        return response;
    }
}
