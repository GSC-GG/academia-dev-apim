package application.usecases;

import java.util.Optional;

import application.repositories.UserRepository;
import domain.entities.User;

public class AuthenticationUseCase {
    
    private final UserRepository userRepository;

    public AuthenticationUseCase(UserRepository userRepository) {
        this.userRepository = userRepository;
    }

    public Optional<User> authenticate(String email) {
        return userRepository.findByEmail(email);
    }
}
