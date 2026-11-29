package com.Aderonke.libraryCatalog.controllers;
import com.Aderonke.libraryCatalog.dtos.responses.CreateAuthorResponse;
import com.Aderonke.libraryCatalog.exceptions.AuthorException;
import com.Aderonke.libraryCatalog.services.AuthorService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
public class AuthorController {

    @Autowired
    private AuthorService authorService;


    @PostMapping("/create-author/{name}")
    public ResponseEntity<CreateAuthorResponse> createAuthor(@PathVariable String name) {
           CreateAuthorResponse response = authorService.createAuthor(name);
           return ResponseEntity.status(HttpStatus.CREATED).body(response);

    }
}
