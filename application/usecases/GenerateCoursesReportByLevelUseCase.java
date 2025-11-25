package application.usecases;

import java.util.Collections;
import java.util.Comparator;
import java.util.List;

import application.repositories.CourseRepository;
import domain.entities.Course;

public class GenerateCoursesReportByLevelUseCase {

    private final CourseRepository courseRepository;

    public GenerateCoursesReportByLevelUseCase(CourseRepository courseRepository) {
        this.courseRepository = courseRepository;
    }

    public List<Course> generateCoursesReportByLevel() {
        List<Course> courses = courseRepository.findByDifficultyLevel(null);
        Collections.sort(courses, Comparator.comparing(Course::getTitle));
        return courses;
    }
}