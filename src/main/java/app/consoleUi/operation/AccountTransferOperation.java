package app.consoleUi.operation;

import app.consoleUi.ConsoleOperation;
import app.consoleUi.ConsoleOperationType;
import app.service.AccountService;
import org.springframework.stereotype.Component;

import java.util.Scanner;

@Component
public class AccountTransferOperation implements ConsoleOperation {
    private final Scanner scanner;
    private final AccountService accountService;

    public AccountTransferOperation(Scanner scanner, AccountService accountService) {
        this.scanner = scanner;
        this.accountService = accountService;
    }

    @Override
    public void execute() {
        System.out.println("Enter source account ID:");
        int fromId = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter target account ID:");
        int toId = Integer.parseInt(scanner.nextLine());
        System.out.println("Enter amount to transfer:");
        double amount = Double.parseDouble(scanner.nextLine());
        accountService.transferAccount(fromId, toId, amount);
        System.out.println("Amount %.2f transferred from account ID %d to account ID %d.".formatted(amount, fromId, toId));
    }

    @Override
    public ConsoleOperationType getType() {
        return ConsoleOperationType.ACCOUNT_TRANSFER;
    }
}
