package com.tenet.ob.core.accounts.service;

import java.util.List;

import com.tenet.ob.core.accounts.dto.category.CategoryRequest;
import com.tenet.ob.core.accounts.dto.category.CategoryResponse;

public interface CategoryService {

    List<CategoryResponse> getAllCategories();

    CategoryResponse getCategoryById(Long id);

    CategoryResponse createCategory(CategoryRequest request);

    CategoryResponse updateCategory(Long id, CategoryRequest request);

    void deleteCategory(Long id);
	
}
