package co.istad.ite.model.service.impl;


import co.istad.ite.mapper.ProductMapper;
import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.entity.Product;
import co.istad.ite.model.repository.ProductRepository;
import co.istad.ite.model.service.ProductService;
import co.istad.ite.model.specification.ProductSpecification;
import jakarta.validation.constraints.NotNull;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.math.BigDecimal;
import java.util.List;
import java.util.NoSuchElementException;

@Service
@RequiredArgsConstructor
public class ProductServiceImpl implements ProductService {

    private final ProductRepository productRepository;
    private final ProductMapper productMapper;


    @Override
    public Page<ProductResponse> findAllProducts(Pageable pageable) {
        Page<Product> products = productRepository.findAll(pageable);
        return products.map(productMapper::mapToResponse);
    }

    @Override
    public ProductResponse findProductById(Integer id) {
        return productRepository.findById(id)
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .map(productMapper::mapToResponse)
                .orElseThrow(() -> new NoSuchElementException(
                        "Product Id:" + id + " not found"
                ));
    }

    @Override
    public Page<ProductResponse> findProductByKeyword(String keyword, Pageable pageable) {

        Page<Product> products;

        if (keyword != null){
            products = productRepository.findProductByNameContainingIgnoreCase(keyword, pageable);
        } else {
            products = productRepository.findAll(pageable);
        }


        return products.map(productMapper::mapToResponse);
    }

    @Override
    public List<ProductResponse> searchProducts(String name, BigDecimal price) {

        Specification<Product> spec = Specification.where((Specification<Product>) null);

        if (name != null && !name.trim().isEmpty()) {
            spec = spec.and(ProductSpecification.hasName(name));
        }

        if (price != null) {
            spec = spec.and(ProductSpecification.isBelowPrice(price));
        }

        return productRepository.findAll(spec)
                .stream()
                .map(productMapper::mapToResponse)
                .toList();
    }

    @Override
    public ProductResponse createProduct(CreateProductRequest createProductRequest) {
        Product saveProduct = productMapper.mapToEntity(createProductRequest);
        saveProduct.setIsDeleted(false);
        return productMapper.mapToResponse(productRepository.save(saveProduct));
    }

    @Override
    public ProductResponse patchProductById(Integer id, CreateProductRequest createProductRequest) {

//        Product updateProduct = productMapper.mapToEntity(createProductRequest);
//        if (!productRepository.existsById(id)){
//            throw new NoSuchElementException("Product id:" + id + "doesn't exist");
//        }

        Product updateProduct = productRepository.findById(id)
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Product Id doesn't exist"));

        if (createProductRequest.name() != null){
            updateProduct.setName(createProductRequest.name());
        }

        if (createProductRequest.description() != null){
            updateProduct.setDescription(createProductRequest.description());
        }

        if (createProductRequest.price() != null){
            updateProduct.setPrice(createProductRequest.price());
        }

        if (createProductRequest.userId() != null){
            updateProduct.setUserId(createProductRequest.userId());
        }

        productRepository.save(updateProduct);
        return productMapper.mapToResponse(updateProduct);
    }

    @Override
    public void deleteProductById(Integer id) {

        if (!productRepository.existsById(id)){
            throw new NoSuchElementException("Product id:" + id + " doesn't exist");
        }

        productRepository.deleteById(id);
    }

    @Override
    public void softDeleteProductById(Integer id) {
        Product softDeleteProduct = productRepository.findById(id)
                .stream()
                .filter(product -> product.getId().equals(id))
                .findFirst()
                .orElseThrow(() -> new NoSuchElementException("Product Id doesn't exist"));

        softDeleteProduct.setIsDeleted(true);
        productRepository.save(softDeleteProduct);

    }


}
