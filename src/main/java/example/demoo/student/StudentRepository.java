package example.demoo.student;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface StudentRepository 
        extends JpaRepository<Student, Long>, 
                JpaSpecificationExecutor<Student> {
	Optional<Student> findByEmailAndPassword(String email, String password);

}
