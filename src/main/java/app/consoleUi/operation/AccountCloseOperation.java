package app.consoleUi.operation;

import app.consoleUi.ConsoleOperation;
import app.consoleUi.ConsoleOperationType;
import app.entity.AccountEntity;
import app.service.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountCloseOperation implements ConsoleOperation {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountCloseOperation(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account ID to close:");
        int id = Integer.parseInt(scanner.nextLine());
        AccountEntity account = accountService.closeAccount(id);
        System.out.println("Account with ID %d has been closed.".formatted(account.getId()));
    }

    @Override
    public ConsoleOperationType getType() {
        return ConsoleOperationType.ACCOUNT_CLOSE;
    }
}
