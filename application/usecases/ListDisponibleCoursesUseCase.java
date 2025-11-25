package application.usecases;

import java.util.List;

import application.repositories.CourseRepository;
import domain.entities.Course;

public class ListDisponibleCoursesUseCase {
    
    private final CourseRepository courseRepository;

    public ListDisponibleCoursesUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }
    
    public List<Course> listDisponibleCourses() {
        return courseRepository.findAllDisponible();
    }
}
