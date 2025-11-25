package application.usecases;

import application.repositories.CourseRepository;
import domain.entities.Course;

public class ManageCourseStatusUseCase {
    
    private final CourseRepository courseRepository;

    public ManageCourseStatusUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public Course manageCourseStatus(Course course) {
        return courseRepository.save(course);
    }
}
