package application.repositories;

import java.util.List;

import domain.entities.Enrollment;
import domain.entities.Student;

public interface EnrollmentRepository {
    public Enrollment save(Enrollment enrollment);
    public List<Enrollment> findByStudent(Student student);
    public int countActiveByStudent(Student student);
    public void delete(Enrollment enrollment);
}
