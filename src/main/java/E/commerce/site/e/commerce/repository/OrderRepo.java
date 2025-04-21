package E.commerce.site.e.commerce.repository;

import E.commerce.site.e.commerce.entity.Order;
import org.springframework.data.jpa.repository.JpaRepository;

public interface OrderRepo extends JpaRepository<Order,Long> {

}
