package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.dtos.responses.CreateAuthorResponse;

public interface AuthorService {

    CreateAuthorResponse createAuthor(String name);


}
