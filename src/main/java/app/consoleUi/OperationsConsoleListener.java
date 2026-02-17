package app.consoleUi;

import jakarta.annotation.PostConstruct;
import org.springframework.stereotype.Component;

import java.util.*;

import static java.lang.String.valueOf;

@Component
public class OperationsConsoleListener {
    private final Map<ConsoleOperationType, ConsoleOperation> operations;
    private final Scanner scanner;

    public OperationsConsoleListener(List<ConsoleOperation> operationsList, Scanner scanner) {
        this.operations = new EnumMap<>(ConsoleOperationType.class);
        operationsList.forEach(command -> operations.put(command.getType(), command));
        this.scanner = scanner;
    }

    @PostConstruct
    public void start() {
        while (true) {
            try {
                Thread.sleep(800); // Dispute over the console System.out && System.err
            } catch (InterruptedException e) {
                throw new RuntimeException(e);
            }
            printCommands();
            try {
                ConsoleOperationType newOperation = ConsoleOperationType.valueOf(valueOf(scanner.nextLine().toUpperCase().trim()));
                executeCommand(newOperation);
            } catch (IllegalArgumentException e) {
                System.err.println("Such a command does not exist");
            }
        }
    }

    private void executeCommand(ConsoleOperationType operation) {
        try {
            ConsoleOperation commandToExecute = operations.get(operation);
            commandToExecute.execute();
        } catch (NumberFormatException e) {
            System.err.println("Incorrect data type!");
        } catch (IllegalArgumentException e) {
            System.err.println(e.getMessage());
        }
    }

    private void printCommands() {
        System.out.println("Please enter one of operation type:");
        Arrays.stream(ConsoleOperationType.values()).forEach(value -> System.out.println("-" + value));
        System.out.print(">>");
    }
}
