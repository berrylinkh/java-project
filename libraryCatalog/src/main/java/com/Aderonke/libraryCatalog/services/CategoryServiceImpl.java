package com.Aderonke.libraryCatalog.services;


import com.Aderonke.libraryCatalog.data.models.Category;
import com.Aderonke.libraryCatalog.data.repositories.CategoryRepository;
import com.Aderonke.libraryCatalog.dtos.responses.CreateCategoryResponse;
import com.Aderonke.libraryCatalog.exceptions.CategoryException;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import static com.Aderonke.libraryCatalog.utils.Mapper.mapToCategory;

@Service
public class CategoryServiceImpl implements CategoryService {

    @Autowired
    private CategoryRepository categoryRepository;

    @Override
    public CreateCategoryResponse createCategory(String categoryName) {
        String convertCategoryName = categoryName.trim().toUpperCase();
        if (categoryRepository.existsByCategoryName(convertCategoryName))
            throw new CategoryException("Category already exists");

        Category category = new Category();
        category.setCategoryName(convertCategoryName);
        Category savedCategory = categoryRepository.save(category);

        return mapToCategory(savedCategory);
    }
}

   /* @Override
    public FindCategoryResponse findById(UUID id) {
        Category category = categoryRepository.findById(id).orElse(null);

        if (category == null) {
            return null;
        }

        FindCategoryResponse response = new FindCategoryResponse();
        response.setId(category.getId());
        response.setCategoryName(category.getCategoryName());


        return response;
    }

    @Override
    public FindCategoryResponse findByCategoryName(String categoryName) {
//        Category category = categoryRepository.findByCategoryName(categoryName).get();

        if (category == null) {
            return null;
        }

        FindCategoryResponse response = new FindCategoryResponse();
        response.setId(category.getId());
        response.setCategoryName(category.getCategoryName());

        return response;
    }

    @Override
    public List<FindCategoryResponse> findByGenre(String genre) {
        List<Category> categories = categoryRepository.findByGenre(genre);   // fix 2: a LIST

        List<FindCategoryResponse> responseList = new ArrayList<>();

        for (Category category : categories) {
            FindCategoryResponse response = new FindCategoryResponse();
            response.setId(category.getId());
            response.setCategoryName(category.getCategoryName());
            responseList.add(response);
        }

        return responseList;
    }

    @Override
    public List<FindCategoryResponse> findAll() {
        List<Category> categories = categoryRepository.findAll();

        List<FindCategoryResponse> responseList = new ArrayList<>();

        for (Category category : categories) {
            FindCategoryResponse response = new FindCategoryResponse();
            response.setId(category.getId());
            response.setCategoryName(category.getCategoryName());
            responseList.add(response);
        }

        return responseList;
    }

    @Override
    public UpdateCategoryResponse updateCategory(UpdateCategoryRequest request) {
        Category category = categoryRepository.findById(request.getId()).orElse(null);

        if (category == null) {
            return null;
        }

        if (request.getCategoryName() != null) {
            category.setCategoryName(request.getCategoryName());
        }

        Category updated = categoryRepository.save(category);

        UpdateCategoryResponse response = new UpdateCategoryResponse();
        response.setId(updated.getId());
        response.setCategoryName(updated.getCategoryName());


        return response;
    }

    @Override
    public void deleteById(UUID id) {
        categoryRepository.deleteById(id);
    }
}*/