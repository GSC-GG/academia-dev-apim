package application.repositories;

import java.util.List;
import java.util.Optional;

import domain.entities.Course;
import domain.enums.DifficultyLevel;

public interface CourseRepository {
    public Course save(Course course);
    public Optional<Course> findByTitle(String title);
    public List<Course> findByDifficultyLevel(DifficultyLevel difficultyLevel);
    public List<Course> findAllDisponible();
}
