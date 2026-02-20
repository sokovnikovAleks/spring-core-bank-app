package app.repository;

import app.entity.AccountEntity;
import app.entity.UserEntity;
import org.springframework.stereotype.Component;

import java.util.*;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class UserRepository {
    private final Map<Integer, UserEntity> users;
    private final Set<String> logins;
    private AtomicInteger idCounter;

    public UserRepository() {
        this.users = new HashMap<>();
        this.logins = new HashSet<>();
        this.idCounter = new AtomicInteger();
    }

    public UserEntity saveUser(String login) {
        if (logins.contains(login)) {
            throw new IllegalArgumentException("Login '%s' has already exits".formatted(login));
        }
        UserEntity user = new UserEntity(idCounter.incrementAndGet(), login);
        users.put(user.getId(), user);
        logins.add(login);
        return user;
    }

    public UserEntity addAccountToUser(int userId, AccountEntity account) {
        UserEntity user = users.get(userId);
        user.addAccount(account);
        return user;
    }

    public UserEntity removeAccountFromUser(int userId, AccountEntity account) {
        UserEntity user = users.get(userId);
        if (user.getAccountsList().size() <= 1) {
            throw new IllegalArgumentException("You can't close a single account");
        }
        user.removeAccount(account);
        return user;
    }

    public List<UserEntity> getAllUsers() {
        return users.values().stream().toList();
    }

    public UserEntity findUserById(int id) {
        UserEntity user = users.get(id);
        if (Objects.isNull(user)) {
            throw new IllegalArgumentException("User with ID: %d doesn't exists".formatted(id));
        }
        return user;
    }
}
