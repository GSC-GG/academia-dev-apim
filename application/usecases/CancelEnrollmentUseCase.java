package application.usecases;

import application.repositories.EnrollmentRepository;
import domain.entities.Enrollment;
import domain.entities.Student;

public class CancelEnrollmentUseCase {
    
    private final EnrollmentRepository enrollmentRepository;

    public CancelEnrollmentUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }
    
    public void cancelEnrollment(Enrollment enrollment) {
        Student student = enrollment.getStudent();
        enrollmentRepository.delete(enrollment);
        student.deleteEnrollment(enrollment);
    }
}
