package infraestructure.persistence;

import java.util.ArrayList;
import java.util.List;

import application.repositories.EnrollmentRepository;
import domain.entities.Enrollment;
import domain.entities.Student;

public class EnrollmentRepositoryInMemory implements EnrollmentRepository {

    private List<Enrollment> enrollments = new ArrayList<>();

    @Override
    public Enrollment save(Enrollment enrollment) {
        enrollments.add(enrollment);
        return enrollment;
    }

    @Override
    public List<Enrollment> findByStudent(Student student) {
        return enrollments
                .stream()
                .filter(enrollment -> student.equals(enrollment.getStudent()))
                .toList();
    }

    @Override
    public int countActiveByStudent(Student student) {
        return enrollments
                .stream()
                .filter(enrollment -> student.equals(enrollment.getStudent()))
                .toArray()
                .length;
    }

    @Override
    public void delete(Enrollment enrollment) {
        enrollments.remove(enrollment);
    }

}
