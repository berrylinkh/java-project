package com.Aderonke.libraryCatalog.data.repositories;

import com.Aderonke.libraryCatalog.data.models.Author;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;
import java.util.UUID;

public interface AuthorRepository extends JpaRepository<Author, UUID> {

    Optional<Author> findById(UUID uuid);

    Optional<Author> findByName(String name);

    boolean existsByName(String name);
}
