package com.Aderonke.libraryCatalog.data.repositories;

import com.Aderonke.libraryCatalog.data.models.Book;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface BookRepository extends JpaRepository<Book, UUID> {
    boolean existsByTitle(String title);

    Optional<Book> findByTitle(String title);

    List<Book> findByAuthorId(UUID id);

    List<Book> findAllByCategoryId(UUID id);
}
