package co.istad.ite.model.dto.response;

public record CategoryResponse (
        Integer id,
        String name,
        String description,
        Boolean isDeleted
) {
}
