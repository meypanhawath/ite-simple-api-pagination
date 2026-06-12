package co.istad.ite.model.service;

import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.entity.Product;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;

import java.math.BigDecimal;
import java.util.List;

public interface ProductService {

    Page<ProductResponse> findAllProducts(Pageable pageable);

    //
    List<ProductResponse> searchProducts(String name, BigDecimal price);

    ProductResponse findProductById(Integer id);
    Page<ProductResponse> findProductByKeyword(String keyword, Pageable pageable);

    ProductResponse createProduct(CreateProductRequest createProductRequest);
    ProductResponse patchProductById(Integer id, CreateProductRequest createProductRequest);
    void deleteProductById(Integer id);
    void softDeleteProductById(Integer id);
}
