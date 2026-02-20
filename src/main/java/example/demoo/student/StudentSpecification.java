package example.demoo.student;
import org.springframework.data.jpa.domain.Specification;
import jakarta.persistence.criteria.Predicate;

import java.util.ArrayList;
import java.util.List;

public class StudentSpecification {

    public static Specification<Student> filterStudents(
            String keyword,
            String department,
            String yearSemester
    ) {
        return (root, query, cb) -> {

            List<Predicate> predicates = new ArrayList<>();

            // 🔍 Search (name OR email OR rollNumber)
            if (keyword != null && !keyword.isEmpty()) {
                predicates.add(
                        cb.or(
                                cb.like(cb.lower(root.get("name")), "%" + keyword.toLowerCase() + "%"),
                                cb.like(cb.lower(root.get("email")), "%" + keyword.toLowerCase() + "%"),
                                cb.like(cb.lower(root.get("rollNumber")), "%" + keyword.toLowerCase() + "%")
                        )
                );
            }

            // 🎯 Filter by department
            if (department != null && !department.isEmpty()) {
                predicates.add(
                        cb.equal(root.get("department"), department)
                );
            }

            // 🎯 Filter by yearSemester
            if (yearSemester != null && !yearSemester.isEmpty()) {
                predicates.add(
                        cb.equal(root.get("yearSemester"), yearSemester)
                );
            }

            return cb.and(predicates.toArray(new Predicate[0]));
        };
    }
}
