package E.commerce.site.e.commerce.repository;

import E.commerce.site.e.commerce.entity.Orderitem;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface OrderItemRepo extends JpaRepository<Orderitem,Long>, JpaSpecificationExecutor<Orderitem> {

}
