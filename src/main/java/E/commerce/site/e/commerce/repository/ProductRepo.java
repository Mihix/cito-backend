package E.commerce.site.e.commerce.repository;

import E.commerce.site.e.commerce.entity.Product;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ProductRepo extends JpaRepository<Product,Long> {

    List<Product> findByCategoryId(Long categoryId);
    List<Product>findByNameOrDescriptionContaining(String name,String description);

    List<Product> findByNameContainingOrDescriptionContaining(String name, String searchValue1);
}
