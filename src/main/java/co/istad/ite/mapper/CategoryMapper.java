package co.istad.ite.mapper;


import co.istad.ite.model.dto.request.CreateCategoryRequest;
import co.istad.ite.model.dto.response.CategoryResponse;
import co.istad.ite.model.entity.Category;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring")
public interface CategoryMapper {

    CategoryResponse mapToResponse(Category category);
    Category mapToEntity(CreateCategoryRequest createCategoryRequest);
}
