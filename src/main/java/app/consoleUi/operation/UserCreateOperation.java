package app.consoleUi.operation;

import app.consoleUi.ConsoleOperation;
import app.consoleUi.ConsoleOperationType;
import app.entity.UserEntity;
import app.service.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class UserCreateOperation implements ConsoleOperation {
    private final Scanner scanner;
    private final UserService userService;

    public UserCreateOperation(Scanner scanner, UserService userService) {
        this.scanner = scanner;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter login for new user:");
        String login = scanner.nextLine();
        UserEntity user = userService.createUser(login);
        System.out.println("User created: " + user.toString());
    }

    @Override
    public ConsoleOperationType getType() {
        return ConsoleOperationType.USER_CREATE;
    }
}
