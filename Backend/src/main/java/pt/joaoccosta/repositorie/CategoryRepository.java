package pt.joaoccosta.repositorie;

import pt.joaoccosta.model.Category;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CategoryRepository extends JpaRepository<Category, Integer> {

    List<Category> findByActive(Boolean active);

    List<Category> findByActiveOrderBySortOrder(Boolean active);
}
