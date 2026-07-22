package pt.joaoccosta.repositorie;

import pt.joaoccosta.model.Product;
import pt.joaoccosta.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ProductRepository extends JpaRepository<Product, Integer> {

    List<Product> findByActive(Boolean active);

    List<Product> findByCategory(Category category);

    List<Product> findByCategoryAndActive(Category category, Boolean active);

    List<Product> findByCategoryAndActiveOrderBySortOrder(Category category, Boolean active);

    List<Product> findByActiveOrderBySortOrder(Boolean active);
}
