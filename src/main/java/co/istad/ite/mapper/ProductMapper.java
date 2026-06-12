package co.istad.ite.mapper;


import co.istad.ite.model.dto.request.CreateProductRequest;
import co.istad.ite.model.dto.response.ProductResponse;
import co.istad.ite.model.entity.Product;
import org.mapstruct.Mapper;

@Mapper(componentModel = "spring", uses = {CategoryMapper.class})
public interface ProductMapper {

    ProductResponse mapToResponse(Product product);
    Product mapToEntity(CreateProductRequest createProductRequest);
}
