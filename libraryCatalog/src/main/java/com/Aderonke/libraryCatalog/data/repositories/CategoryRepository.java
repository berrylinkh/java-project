package com.Aderonke.libraryCatalog.data.repositories;


import com.Aderonke.libraryCatalog.data.models.Category;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

public interface CategoryRepository extends JpaRepository<Category, UUID> {



    boolean existsByCategoryName(String CategoryName);

    Optional<Category> findByCategoryName(String categoryName);

    Optional<Category> findById(UUID id);

//    List <Category> findByCategoryName(String categoryName);
}
