package application.repositories;

import domain.entities.Student;

public interface StudentRepository {
    public Student save(Student user);
    public Student findByEmail(String email);
}
