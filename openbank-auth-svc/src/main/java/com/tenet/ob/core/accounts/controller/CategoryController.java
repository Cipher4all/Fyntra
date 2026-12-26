package com.tenet.ob.core.accounts.controller;

import java.util.List;

import org.springframework.http.HttpStatus;
import org.springframework.http.MediaType;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.*;

import com.tenet.ob.core.accounts.dto.category.CategoryRequest;
import com.tenet.ob.core.accounts.dto.category.CategoryResponse;
import com.tenet.ob.core.accounts.service.CategoryService;

import jakarta.validation.Valid;

@RestController
@Validated
@CrossOrigin
@RequestMapping("/v1/categories")
public class CategoryController {

	private final CategoryService categoryService;

	public CategoryController(CategoryService categoryService) {
		this.categoryService = categoryService;
	}

	@GetMapping(produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<List<CategoryResponse>> getAllCategories() {

		return ResponseEntity.ok(categoryService.getAllCategories());
	}

	@GetMapping(value = "/{id}", produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<CategoryResponse> getCategoryById(@PathVariable Long id) {

		return ResponseEntity.ok(categoryService.getCategoryById(id));
	}

	@PostMapping(consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<CategoryResponse> createCategory(@Valid @RequestBody CategoryRequest request) {

		CategoryResponse response = categoryService.createCategory(request);

		return ResponseEntity.status(HttpStatus.CREATED).body(response);
	}

	@PutMapping(value = "/{id}", consumes = MediaType.APPLICATION_JSON_VALUE, produces = MediaType.APPLICATION_JSON_VALUE)
	public ResponseEntity<CategoryResponse> updateCategory(@PathVariable Long id,
			@Valid @RequestBody CategoryRequest request) {

		return ResponseEntity.ok(categoryService.updateCategory(id, request));
	}

	@DeleteMapping("/{id}")
	public ResponseEntity<Void> deleteCategory(@PathVariable Long id) {

		categoryService.deleteCategory(id);

		return ResponseEntity.noContent().build();
	}
}