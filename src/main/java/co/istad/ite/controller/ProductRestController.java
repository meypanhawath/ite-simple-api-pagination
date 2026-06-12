package co.istad.ite.controller;


import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.service.ProductService;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.web.bind.annotation.*;

import java.math.BigDecimal;
import java.util.List;

@RestController
@RequestMapping("api/v1/products")
@RequiredArgsConstructor
public class ProductRestController {

    private final ProductService productService;


    @GetMapping("")
    public Page<ProductResponse> getAllProducts(Pageable pageable){

        return productService.findAllProducts(pageable);
    }

    @GetMapping("{id}")
    public ProductResponse getProductById(@PathVariable Integer id){
        return productService.findProductById(id);
    }

    @GetMapping("/searchByKeyword")
    public Page<ProductResponse> getAllProductsByKeyword(@RequestParam String keyword,
                                                         Pageable pageable){

        return productService.findProductByKeyword(keyword, pageable);
    }


    //
    @GetMapping("/search")
    public List<ProductResponse> searchProducts(@RequestParam String name,
                                                @RequestParam BigDecimal price){
        return productService.searchProducts(name, price);
    }

    @PostMapping("")
    public ProductResponse createProduct(@RequestBody CreateProductRequest createProductRequest){
        return productService.createProduct(createProductRequest);
    }

    @PatchMapping("{id}")
    public ProductResponse patchProductById(@PathVariable Integer id,
                                            @RequestBody CreateProductRequest createProductRequest){
        return productService.patchProductById(id, createProductRequest);
    }

    @DeleteMapping("{id}")
    public void softDeleteProductById(@PathVariable Integer id){
        productService.softDeleteProductById(id);
    }


}
