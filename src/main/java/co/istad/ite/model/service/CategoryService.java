package co.istad.ite.model.service;


import co.istad.ite.model.dto.request.CreateCategoryRequest;
import co.istad.ite.model.dto.response.CategoryResponse;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

public interface CategoryService {

    Page<CategoryResponse> findAllCategories(Pageable pageable);
    CategoryResponse findCategoryById(Integer id);
    CategoryResponse createCategory(CreateCategoryRequest createCategoryRequest);
    CategoryResponse patchCategoryById(Integer id, CreateCategoryRequest createCategoryRequest);
    void deleteCategoryById(Integer id);
    void softDeleteCategoryById(Integer id);
}
