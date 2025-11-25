package application.usecases;

import application.repositories.UserRepository;
import domain.entities.User;

public class SaveUserUseCase {
    
    private final UserRepository userRepository;

    public SaveUserUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public void saveUser(User user) {
        userRepository.save(user);
    }
}
