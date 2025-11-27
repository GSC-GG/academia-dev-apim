package infraestructure.persistence;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

import application.repositories.CourseRepository;
import domain.entities.Course;
import domain.enums.CourseStatus;
import domain.enums.DifficultyLevel;

public class CourseRepositoryInMemory implements CourseRepository {
    
    private Map<String, Course> courses = new HashMap<>();

    @Override
    public Course save(Course course) {
        return courses.put(course.getTitle(), course);
    }

    @Override
    public Course findByTitle(String title) {
        return courses.get(title);
    }

    @Override
    public List<Course> findByDifficultyLevel(DifficultyLevel difficultyLevel) {
        return courses.values()
                .stream()
                .filter(course -> difficultyLevel.equals(course.getDifficultyLevel()))
                .toList();
    }

    @Override
    public List<Course> findAllDisponible() {
        return courses.values()
                .stream()
                .filter(course -> CourseStatus.ACTIVE.equals(course.getStatus()))
                .toList();
    }
}
