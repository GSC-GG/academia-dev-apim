package application.usecases;

import java.util.List;

import application.repositories.EnrollmentRepository;
import domain.entities.Enrollment;
import domain.entities.Student;

public class VerifyEnrollmentsUseCase {
    
    private final EnrollmentRepository enrollmentRepository;

    public VerifyEnrollmentsUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public List<Enrollment> verifyEnrollments(Student student) {
        return enrollmentRepository.findByStudent(student);
    }
}
