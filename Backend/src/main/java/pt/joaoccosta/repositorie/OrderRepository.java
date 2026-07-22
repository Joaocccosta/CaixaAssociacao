package pt.joaoccosta.repositorie;

import pt.joaoccosta.model.Order;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.Instant;
import java.util.List;

@Repository
public interface OrderRepository extends JpaRepository<Order, Integer> {

    List<Order> findByCreatedAtBetween(Instant from, Instant to);
}
