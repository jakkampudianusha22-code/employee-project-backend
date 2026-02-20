package example.demoo.employee;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;
import java.util.ArrayList;
import java.util.List;

public class EmployeeSpecification {// dynamic search and filter logic for Employee entity

    public static Specification<Employee> filterEmployees(
            String keyword,
            String department) {

        return (root, query, criteriaBuilder) -> {

            List<Predicate> predicates = new ArrayList<>();

            // Search by name
            if (keyword != null && !keyword.isEmpty()) {
                predicates.add(
                    criteriaBuilder.like(
                        criteriaBuilder.lower(root.get("name")),
                        "%" + keyword.toLowerCase() + "%"
                    )
                );
            }

            // Filter by department
            if (department != null && !department.isEmpty()) {
                predicates.add(
                    criteriaBuilder.equal(root.get("department"), department)
                );
            }

            return criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }
}
