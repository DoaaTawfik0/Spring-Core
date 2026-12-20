package com.doaatawfik.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public record AnimeRequest(
        @NotBlank(message = "Name can't be empty")
        @Size(min = 2, max = 100, message = "Name must be between 2 and 100 characters")
        String name,

        @NotBlank(message = "Description can't be empty")
        @Size(max = 1000, message = "Description can't exceed 1000 characters")
        String description
) {
}
