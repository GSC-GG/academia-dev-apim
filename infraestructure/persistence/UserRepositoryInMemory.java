package infraestructure.persistence;

import java.util.HashMap;
import java.util.Map;

import application.repositories.UserRepository;
import domain.entities.User;

public class UserRepositoryInMemory implements UserRepository {

    private Map<String, User> users = new HashMap<>();

    @Override
    public User save(User user) {
        return users.put(user.getEmail(), user);
    }

    @Override
    public User findByEmail(String email) {
        return users.get(email);
    }
}
