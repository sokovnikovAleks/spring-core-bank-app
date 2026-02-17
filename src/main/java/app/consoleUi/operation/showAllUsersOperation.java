package app.consoleUi.operation;

import app.consoleUi.ConsoleOperation;
import app.consoleUi.ConsoleOperationType;
import app.entity.UserEntity;
import app.service.UserService;
import org.springframework.stereotype.Component;

import java.util.List;

@Component
public class showAllUsersOperation implements ConsoleOperation {
    private final UserService userService;

    public showAllUsersOperation(UserService userService) {
        this.userService = userService;
    }

    @Override
    public void execute() {
        List<UserEntity> users = userService.showAllUsers();
        users.forEach(System.out::println);
    }

    @Override
    public ConsoleOperationType getType() {
        return ConsoleOperationType.SHOW_ALL_USERS;
    }
}
