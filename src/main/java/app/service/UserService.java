package app.service;

import app.entity.AccountEntity;
import app.entity.UserEntity;
import app.repository.AccountRepository;
import app.repository.UserRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UserService {
    private final UserRepository userRepository;
    private final AccountRepository accountRepository;

    public UserService(UserRepository userRepository, AccountRepository accountRepository) {
        this.userRepository = userRepository;
        this.accountRepository = accountRepository;
    }

    public UserEntity createUser(String login) {
        UserEntity user = userRepository.saveUser(login);
        AccountEntity account = accountRepository.saveAccount(user.getId(), 500); // add from application.properties
        userRepository.addAccountToUser(user.getId(), account);
        return user;
    }

    public List<UserEntity> showAllUsers() {
        return userRepository.getAllUsers();
    }

    public UserEntity findUserById(int id) {
        return userRepository.findUserById(id);
    }
}
