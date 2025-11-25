package application.usecases;

import application.repositories.EnrollmentRepository;
import domain.entities.Course;
import domain.entities.Enrollment;
import domain.entities.Student;
import domain.exceptions.EnrollmentException;

public class EnrollInCourseUseCase {
    
    private final EnrollmentRepository enrollmentRepository;

    public EnrollInCourseUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment enrollInCourse(Student student, Course course) throws EnrollmentException {
        Enrollment enrollment = student.enrollInCourse(course);
        return enrollmentRepository.save(enrollment);
    }
}
