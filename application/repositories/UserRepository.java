package application.repositories;

import domain.entities.User;

public interface UserRepository {
    public User save(User user);
    public User findByEmail(String email);
}