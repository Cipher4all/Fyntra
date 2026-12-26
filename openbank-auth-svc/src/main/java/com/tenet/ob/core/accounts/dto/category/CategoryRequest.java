package com.tenet.ob.core.accounts.dto.category;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record CategoryRequest(

        @NotBlank(message = "Category name cannot be blank")
        @Size(max = 100, message = "Category name cannot exceed 100 characters")
        String categoryName,

        @Size(max = 255, message = "Description cannot exceed 255 characters")
        String description

) {
}