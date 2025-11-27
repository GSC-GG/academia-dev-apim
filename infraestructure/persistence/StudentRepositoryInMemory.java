package infraestructure.persistence;

import java.util.HashMap;
import java.util.Map;

import application.repositories.StudentRepository;
import domain.entities.Student;

public class StudentRepositoryInMemory implements StudentRepository {

    private Map<String, Student> students = new HashMap<>();

    @Override
    public Student save(Student student) {
        return students.put(student.getEmail(), student);
    }

    @Override
    public Student findByEmail(String email) {
        return students.get(email);
    }
}
