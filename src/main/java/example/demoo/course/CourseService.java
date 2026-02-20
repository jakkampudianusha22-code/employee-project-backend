
package example.demoo.course;

import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CourseService {

    private final CourseRepository repo;

    public CourseService(CourseRepository repo) {
        this.repo = repo;
    }

    public List<Course> getAll() {
        return repo.findAll();
    }

    public Course getById(Long id) {
        return repo.findById(id).orElse(null);
    }

    public Course save(Course course) {
        return repo.save(course);
    }

    public Course update(Long id, Course course) {
        course.setId(id);
        return repo.save(course);
    }

    public void delete(Long id) {
        repo.deleteById(id);
    }
}

