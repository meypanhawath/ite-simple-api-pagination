package co.istad.ite.model.dto.response;

import java.math.BigDecimal;

public record ProductResponse(
        Integer id,
        String name,
        String description,
        BigDecimal price,
        Integer userId,
        Boolean isDeleted,
        CategoryResponse category
) {
}
