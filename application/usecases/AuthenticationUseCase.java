package application.usecases;

import application.repositories.UserRepository;
import domain.entities.User;

public class AuthenticationUseCase {
    
    private final UserRepository userRepository;

    public AuthenticationUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public User execute(String email) {
        return userRepository.findByEmail(email);
    }
}
