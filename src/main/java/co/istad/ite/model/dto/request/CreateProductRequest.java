package co.istad.ite.model.dto.request;

import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;

import java.math.BigDecimal;

public record CreateProductRequest(
        @Size(max = 100)
        String name,
        String description,
        @Positive
        BigDecimal price,
        Integer userId,
        Boolean isDeleted
) {
}
