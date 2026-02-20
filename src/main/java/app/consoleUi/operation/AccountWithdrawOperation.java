package app.consoleUi.operation;

import app.consoleUi.ConsoleOperation;
import app.consoleUi.ConsoleOperationType;
import app.service.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountWithdrawOperation implements ConsoleOperation {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountWithdrawOperation(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter account ID to withdraw from:");
        int id = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter amount to withdraw:");
        double amount = Double.parseDouble(scanner.nextLine());
        accountService.withdrawAccount(id, amount);
        System.out.println("Amount %.2f withdrawn to account ID: %d".formatted(amount, id));
    }

    @Override
    public ConsoleOperationType getType() {
        return ConsoleOperationType.ACCOUNT_WITHDRAW;
    }
}
