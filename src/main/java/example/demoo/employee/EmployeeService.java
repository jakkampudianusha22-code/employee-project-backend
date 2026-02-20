package example.demoo.employee;
import java.util.List;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;

@Service
public class EmployeeService {

    private final EmployeeRepository repo;

    public EmployeeService(EmployeeRepository repo) {
        this.repo = repo;
    }

    public List<Employee> getAll() {
        return repo.findAll();
    } 
    public Employee getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Employee save(Employee employee) {
        return repo.save(employee);
    }

    public Employee update(Long id, Employee employee) {
        Employee existing = repo.findById(id).orElse(null);
        if (existing != null) {
            existing.setName(employee.getName());
            existing.setSalary(employee.getSalary());
            existing.setEmail(employee.getEmail());
            existing.setDepartment(employee.getDepartment());
            existing.setSkills(employee.getSkills());
            return repo.save(existing);
        }
        return null;
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }

    public List<Employee> getRecentEmployees() {
        return repo.findTop5ByOrderByCreatedAtDesc();
    }
    public Page<Employee> getEmployees(
            String keyword,
            String department,
            Pageable pageable) {

        Specification<Employee> spec =
            EmployeeSpecification.filterEmployees(keyword, department);

        return repo.findAll(spec, pageable);
}
}
