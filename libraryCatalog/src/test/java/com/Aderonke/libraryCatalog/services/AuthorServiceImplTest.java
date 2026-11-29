package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.data.models.Author;
import com.Aderonke.libraryCatalog.data.repositories.AuthorRepository;
import com.Aderonke.libraryCatalog.dtos.responses.CreateAuthorResponse;
import com.Aderonke.libraryCatalog.exceptions.AuthorException;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.transaction.annotation.Transactional;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;


@SpringBootTest
@Transactional
public class AuthorServiceImplTest {
    @Autowired
    private AuthorService authorService;

    @Autowired
    private AuthorRepository authorRepository;

    @BeforeEach
    public void setup() {
        authorRepository.deleteAll();
    }

    @Test
    public void testCreateAuthor() {
        String name = "Aderonke Adeniyi";
        CreateAuthorResponse response = authorService.createAuthor(name); ;
        Author author = authorRepository.findByName(name).get();
        assertEquals(response.getId(), author.getId());
    }

    @Test
    public void testCreateAuthorWithNullValue() {
        assertThrows(AuthorException.class, () -> authorService.createAuthor(null));
    }

    @Test
    public void testCreateAuthorWithEmptyValue() {
        assertThrows(AuthorException.class, () -> authorService.createAuthor(""));
    }

    @Test
    public void testCreateAuthorWhenAuthorExists() {
        String name = "Aderonke Adeniyi";
        CreateAuthorResponse response = authorService.createAuthor(name); ;
        Author author = authorRepository.findByName(name).get();
        assertThrows(AuthorException.class, () -> authorService.createAuthor(name));
    }
}
