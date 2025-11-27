package application.usecases;

import application.repositories.StudentRepository;
import application.repositories.UserRepository;
import domain.entities.Student;

public class EnrollStudentUseCase {
    
    private final StudentRepository studentRepository;
    private final UserRepository userRepository;

    public EnrollStudentUseCase(StudentRepository studentRepository, UserRepository userRepository) {
        this.studentRepository = studentRepository;
        this.userRepository = userRepository;
    }

    public void execute(Student student) {
        studentRepository.save(student);
        userRepository.save(student);
    }
}
