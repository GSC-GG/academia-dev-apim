package application.repositories;

import java.util.Optional;

import domain.entities.Student;

public interface StudentRepository {
    public Student save(Student user);
    public Optional<Student> findByEmail(String email);
}
