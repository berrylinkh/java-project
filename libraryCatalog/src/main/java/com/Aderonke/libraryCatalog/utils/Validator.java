package com.Aderonke.libraryCatalog.utils;

import com.Aderonke.libraryCatalog.dtos.requests.CreateBookRequest;
import com.Aderonke.libraryCatalog.exceptions.AuthorException;
import com.Aderonke.libraryCatalog.exceptions.BookException;
import com.Aderonke.libraryCatalog.exceptions.CategoryException;


public class Validator {
    public static void validate(CreateBookRequest request){
        if(request.getTitle() == null || request.getTitle().isEmpty()){
            throw new BookException("Title cannot be empty");
        }
        if (request.getYear() == null || request.getYear() <= 0){
            throw new BookException("Year cannot be negative or zero");
        }
        if(request.getAuthorId() == null ){
            throw new BookException("Author Id cannot be empty");
        }

    }
    public static void validate(String name){
        if(name==null || name.isEmpty()){
            throw new AuthorException("Author name cannot be empty");
        }
    }
}
