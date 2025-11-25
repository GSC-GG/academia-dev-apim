package application.usecases;

import application.repositories.EnrollmentRepository;
import domain.entities.Enrollment;
import domain.exceptions.EnrollmentException;

public class UpdateProgressUseCase {
    
    private final EnrollmentRepository enrollmentRepository;

    public UpdateProgressUseCase(EnrollmentRepository enrollmentRepository) {
        this.enrollmentRepository = enrollmentRepository;
    }

    public Enrollment updateProgress(Enrollment enrollment, int value) throws EnrollmentException {
        enrollment.addProgressPercentage(value);
        return enrollmentRepository.save(enrollment);
    }
}
