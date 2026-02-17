package app.repository;

import app.entity.AccountEntity;
import org.springframework.stereotype.Component;

import java.util.HashMap;
import java.util.Map;
import java.util.Objects;
import java.util.concurrent.atomic.AtomicInteger;

@Component
public class AccountRepository {
    private final Map<Integer, AccountEntity> accounts;
    private AtomicInteger idCounter;

    public AccountRepository() {
        this.accounts = new HashMap<>();
        this.idCounter = new AtomicInteger();
    }

    public AccountEntity saveAccount(int userId, double initialMoneyAmount) {
        AccountEntity account = new AccountEntity(idCounter.incrementAndGet(), userId, initialMoneyAmount);
        accounts.put(account.getId(), account);
        return account;
    }

    public AccountEntity removeAccount(int id) {
        AccountEntity account = accounts.remove(id);
        if (Objects.isNull(account)) {
            throw new IllegalArgumentException("Account with ID: %d doesn't exists".formatted(id));
        }
        return account;
    }

    public AccountEntity findAccountById(int id) {
        AccountEntity account = accounts.get(id);
        if (Objects.isNull(account)) {
            throw new IllegalArgumentException("Account with ID: %d doesn't exists".formatted(id));
        }
        return account;
    }
}
