package application.usecases;

import application.repositories.StudentRepository;
import domain.entities.Student;

public class EnrollStudentUseCase {
    
    private final StudentRepository studentRepository;

    public EnrollStudentUseCase(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public void enrollStudent(Student student) {
        studentRepository.save(student);
    }
}
