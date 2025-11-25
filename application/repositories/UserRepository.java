package application.repositories;

import java.util.Optional;

import domain.entities.User;

public interface UserRepository {
    public User save(User user);
    public Optional<User> findByEmail(String email);
}