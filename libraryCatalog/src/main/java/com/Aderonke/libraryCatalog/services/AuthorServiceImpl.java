package com.Aderonke.libraryCatalog.services;


import com.Aderonke.libraryCatalog.data.models.Author;
import com.Aderonke.libraryCatalog.data.repositories.AuthorRepository;
import com.Aderonke.libraryCatalog.dtos.responses.CreateAuthorResponse;
import com.Aderonke.libraryCatalog.exceptions.AuthorException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import static com.Aderonke.libraryCatalog.utils.Mapper.mapToAuthor;
import static com.Aderonke.libraryCatalog.utils.Validator.validate;


@Service
public class AuthorServiceImpl implements AuthorService {

    @Autowired
    private AuthorRepository authorRepository;

    @Override
    public CreateAuthorResponse createAuthor(String name) {
        validate(name);
        if (authorRepository.existsByName(name)) {
            throw new AuthorException("Author already exists");
        };
        Author  author = new Author();
        author.setName(name);
        Author savedAuthor = authorRepository.save(author);

        return mapToAuthor(savedAuthor);
    }
}
