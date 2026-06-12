package co.istad.ite.model.service.impl;


import co.istad.ite.exception.ResourceAlreadyExistException;
import co.istad.ite.mapper.CategoryMapper;
import co.istad.ite.model.dto.request.CreateCategoryRequest;
import co.istad.ite.model.dto.response.CategoryResponse;
import co.istad.ite.model.entity.Category;
import co.istad.ite.model.repository.CategoryRepository;
import co.istad.ite.model.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;

import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class CategoryServiceImpl implements CategoryService {


    private final CategoryRepository categoryRepository;
    private final CategoryMapper categoryMapper;

    @Override
    public Page<CategoryResponse> findAllCategories(Pageable pageable) {
        Page<Category> categories = categoryRepository.findAll(pageable);
        return categories.map(categoryMapper::mapToResponse);
    }

    @Override
    public CategoryResponse findCategoryById(Integer id) {
        return categoryRepository.findById(id).stream()
                .filter(category -> category.getId().equals(id))
                .findFirst()
                .map(categoryMapper::mapToResponse)
                .orElseThrow(() -> new NoSuchElementException("Category id:" + id + " not found"));
    }

    @Override
    public CategoryResponse createCategory(CreateCategoryRequest createCategoryRequest) {

        if (categoryRepository.existsByName(createCategoryRequest.name())){
            throw new ResourceAlreadyExistException("Category " + createCategoryRequest.name() + " already existed");
        }

        Category saveCategory = categoryMapper.mapToEntity(createCategoryRequest);
        saveCategory.setIsDeleted(false);

        return categoryMapper.mapToResponse(categoryRepository.save(saveCategory));
    }

    @Override
    public CategoryResponse patchCategoryById(Integer id, CreateCategoryRequest createCategoryRequest) {

        Category updateCategory = categoryMapper.mapToEntity(createCategoryRequest);
        if (!categoryRepository.existsById(id)){
            throw new NoSuchElementException("Category id:" + id + " doesn't existed");
        }

        if (createCategoryRequest.name() != null){
            updateCategory.setName(createCategoryRequest.name());
        }

        if (createCategoryRequest.description() != null){
            updateCategory.setDescription(createCategoryRequest.description());
        }

        categoryRepository.save(updateCategory);
        return categoryMapper.mapToResponse(updateCategory);
    }

    @Override
    public void deleteCategoryById(Integer id) {
        if (!categoryRepository.existsById(id)){
            throw new NoSuchElementException("category id:" + id + " doesn't existed");
        }

        categoryRepository.deleteById(id);
    }

    @Override
    public void softDeleteCategoryById(Integer id) {

        Category softDeleteCategory = categoryRepository.findById(id)
                .orElseThrow(() -> new NoSuchElementException("Category id:" + id + "doesn't exist"));

        softDeleteCategory.setIsDeleted(true);
        categoryRepository.save(softDeleteCategory);

    }
}
