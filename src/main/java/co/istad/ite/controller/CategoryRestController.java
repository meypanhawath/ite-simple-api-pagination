package co.istad.ite.controller;


import co.istad.ite.model.dto.request.CreateCategoryRequest;
import co.istad.ite.model.dto.response.CategoryResponse;
import co.istad.ite.model.service.CategoryService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("api/v1/categories")
@RequiredArgsConstructor

public class CategoryRestController {

    private final CategoryService categoryService;


    @GetMapping("")
    public Page<CategoryResponse> getAllCategories (Pageable pageable){
        return categoryService.findAllCategories(pageable);
    }

    @GetMapping("{id}")
    public CategoryResponse getCategoryById(@PathVariable Integer id){
        return categoryService.findCategoryById(id);
    }

    @PostMapping()
    @ResponseStatus(HttpStatus.CREATED)
    public CategoryResponse createCategory (@RequestBody CreateCategoryRequest createCategoryRequest){
        return categoryService.createCategory(createCategoryRequest);
    }

    @PatchMapping("{id}")
    public CategoryResponse patchCategoryById(@PathVariable Integer id,
                                              @RequestBody CreateCategoryRequest createCategoryRequest){
        return categoryService.patchCategoryById(id, createCategoryRequest);
    }

    @DeleteMapping("{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteCategoryById(@PathVariable Integer id){
        categoryService.softDeleteCategoryById(id);
    }
}
