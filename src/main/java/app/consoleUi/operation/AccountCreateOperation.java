package app.consoleUi.operation;

import app.consoleUi.ConsoleOperation;
import app.consoleUi.ConsoleOperationType;
import app.entity.AccountEntity;
import app.entity.UserEntity;
import app.service.AccountService;
import app.service.UserService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountCreateOperation implements ConsoleOperation {
    private final Scanner scanner;
    private final AccountService accountService;
    private final UserService userService;

    public AccountCreateOperation(Scanner scanner, AccountService accountService, UserService userService) {
        this.scanner = scanner;
        this.accountService = accountService;
        this.userService = userService;
    }

    @Override
    public void execute() {
        System.out.println("Enter the user id for which to create an account:");
        int userId = Integer.parseInt(scanner.nextLine());
        AccountEntity account = accountService.createAccount(userId);
        UserEntity user = userService.findUserById(account.getUserId());
        System.out.println("New account created with ID: %d for user: %s".formatted(account.getId(), user.getLogin()));
    }

    @Override
    public ConsoleOperationType getType() {
        return ConsoleOperationType.ACCOUNT_CREATE;
    }
}
