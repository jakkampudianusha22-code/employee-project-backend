package example.demoo.signup.dto;

import java.util.Optional;
import org.springframework.data.jpa.repository.JpaRepository;

public interface SignupUserRepository extends JpaRepository<SignupUser, Long> {
    Optional<SignupUser> findByEmail(String email);
}
