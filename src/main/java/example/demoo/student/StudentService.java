package example.demoo.student;
import org.springframework.stereotype.Service;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import java.util.List;

@Service
public class StudentService {

    private final StudentRepository repo;

    public StudentService(StudentRepository repo) {
        this.repo = repo;
    }

    public List<Student> getAll() {
        return repo.findAll();
    }

    public Student getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Student save(Student student) {
        return repo.save(student);
    }

    public Student update(Long id, Student student) {
        Student s = repo.findById(id).orElse(null);
        if (s != null) {
            s.setRollNumber(student.getRollNumber());
            s.setName(student.getName());
            s.setGender(student.getGender());
            s.setDob(student.getDob());
            s.setAge(student.getAge());
            s.setEmail(student.getEmail());
            s.setMobile(student.getMobile());
            s.setDepartment(student.getDepartment());
            s.setYearSemester(student.getYearSemester());
            s.setSection(student.getSection());
            s.setAdmissionNumber(student.getAdmissionNumber());
            s.setAdmissionDate(student.getAdmissionDate());
            s.setAcademicYear(student.getAcademicYear());
            s.setCurrentStatus(student.getCurrentStatus());
            return repo.save(s);
        }
        return null;
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
    public Page<Student> getStudents(
            String keyword,
            String department,
            String yearSemester,
            Pageable pageable
    ) {

        Specification<Student> spec =
                StudentSpecification.filterStudents(keyword, department, yearSemester);

        return repo.findAll(spec, pageable);
    }

	
}
