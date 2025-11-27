package application.usecases;

import application.repositories.StudentRepository;
import application.repositories.UserRepository;
import domain.entities.Student;
import domain.entities.User;

public class SaveUserUseCase {
    
    private final UserRepository userRepository;
    private final StudentRepository studentRepository;

    public SaveUserUseCase(UserRepository userRepository, StudentRepository studentRepository) {
        this.userRepository = userRepository;
        this.studentRepository = studentRepository;
    }

    public void execute(User user) {
        userRepository.save(user);
        if (user.getClass() == Student.class) {
            studentRepository.save((Student) user);
        }
    }
}
