package com.tenet.ob.core.accounts.serviceImpl;

import java.util.List;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.tenet.ob.core.accounts.dto.category.CategoryRequest;
import com.tenet.ob.core.accounts.dto.category.CategoryResponse;
import com.tenet.ob.core.accounts.entities.Category;
import com.tenet.ob.core.accounts.repository.CategoryRepository;
import com.tenet.ob.core.accounts.service.CategoryService;

@Service
public class CategoryServiceImpl implements CategoryService {

	private final CategoryRepository categoryRepository;

	public CategoryServiceImpl(CategoryRepository categoryRepository) {
		this.categoryRepository = categoryRepository;
	}

	@Override
	@Transactional(readOnly = true)
	public List<CategoryResponse> getAllCategories() {

		return categoryRepository.findAll().stream().map(this::mapToResponse).toList();
	}

	@Override
	@Transactional(readOnly = true)
	public CategoryResponse getCategoryById(Long id) {

		Category category = findCategoryById(id);

		return mapToResponse(category);
	}

	@Override
	@Transactional
	public CategoryResponse createCategory(CategoryRequest request) {

		if (categoryRepository.existsByCategoryNameIgnoreCase(request.categoryName())) {

			throw new IllegalArgumentException("Category already exists: " + request.categoryName());
		}

		Category category = new Category();

		category.setName(request.categoryName());
		category.setDescription(request.description());

		Category savedCategory = categoryRepository.save(category);

		return mapToResponse(savedCategory);
	}

	@Override
	@Transactional
	public CategoryResponse updateCategory(Long id, CategoryRequest request) {

		Category category = findCategoryById(id);

		if (categoryRepository.existsByCategoryNameIgnoreCase(request.categoryName())) {

			throw new IllegalArgumentException("Category already exists: " + request.categoryName());
		}

		category.setName(request.categoryName());
		category.setDescription(request.description());

		Category updatedCategory = categoryRepository.save(category);

		return mapToResponse(updatedCategory);
	}

	@Override
	@Transactional
	public void deleteCategory(Long id) {

		Category category = findCategoryById(id);

		categoryRepository.delete(category);
	}

	private Category findCategoryById(Long id) {

		return categoryRepository.findById(id)
				.orElseThrow(() -> new RuntimeException("Category not found with id: " + id));
	}

	private CategoryResponse mapToResponse(Category category) {

		return new CategoryResponse(category.getId(), category.getName(), category.getDescription(),
				category.getCreatedAt());
	}

}
