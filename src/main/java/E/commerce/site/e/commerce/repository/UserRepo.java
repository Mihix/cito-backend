package E.commerce.site.e.commerce.repository;

import E.commerce.site.e.commerce.entity.User;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UserRepo extends JpaRepository<User,Long> {

    Optional<User>findByEmail(String email);
}
