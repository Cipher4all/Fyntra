package com.tenet.ob.core.accounts.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import com.tenet.ob.core.accounts.entities.Category;

public interface CategoryRepository extends JpaRepository<Category, Long>{

	boolean existsByCategoryNameIgnoreCase(String categoryName);
}
