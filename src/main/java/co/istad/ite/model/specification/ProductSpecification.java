package co.istad.ite.model.specification;

import co.istad.ite.model.entity.Product;
import org.springframework.data.jpa.domain.Specification;

import java.math.BigDecimal;

public class ProductSpecification {

    public static Specification<Product> hasName(String name) {
        return (root, query, cb) -> cb.like(root.get("name"), "%" + name + "%");
    }

    public static Specification<Product> isBelowPrice(BigDecimal price){
        return ((root, query, cb) -> cb.lessThan(root.get("price"), price));
    }

}
