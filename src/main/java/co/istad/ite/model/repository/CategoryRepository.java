package co.istad.ite.model.repository;


import co.istad.ite.model.entity.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    // use DQM
    Boolean existsByName(String name);

}
