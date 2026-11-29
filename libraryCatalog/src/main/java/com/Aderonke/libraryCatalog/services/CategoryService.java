package com.Aderonke.libraryCatalog.services;

import com.Aderonke.libraryCatalog.dtos.responses.CreateCategoryResponse;

public interface CategoryService {

    CreateCategoryResponse createCategory(String categoryName);

//    FindCategoryResponse findById(UUID id);
//
//
//    List<FindCategoryResponse> findByCategoryName(String genre);
//
//    List<FindCategoryResponse> findAll();
//
//    void deleteById(UUID id);
}