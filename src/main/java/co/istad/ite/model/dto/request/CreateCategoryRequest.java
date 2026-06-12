package co.istad.ite.model.dto.request;

import jakarta.validation.constraints.Size;

public record CreateCategoryRequest (
        @Size(max = 100)
        String name,
        String description
) {
}
