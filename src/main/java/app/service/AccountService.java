package app.service;

import app.entity.AccountEntity;
import app.entity.UserEntity;
import app.repository.AccountRepository;
import app.repository.UserRepository;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class AccountService {
    private final AccountRepository accountRepository;
    private final UserRepository userRepository;
    private final double deafultAmount;
    private final double transferCommission;

    public AccountService(AccountRepository accountRepository,
                          UserRepository userRepository,
                          @Value("${account.default-amount}") double defaultAmount,
                          @Value("${account.transfer-commission}") double transferCommission) {
        this.accountRepository = accountRepository;
        this.userRepository = userRepository;
        this.deafultAmount = defaultAmount;
        this.transferCommission = transferCommission;
    }

    public AccountEntity createAccount(int userId) {
        UserEntity user = userRepository.findUserById(userId);
        AccountEntity account = accountRepository.saveAccount(user.getId(), deafultAmount);
        userRepository.addAccountToUser(user.getId(), account);
        return account;
    }

    public AccountEntity closeAccount(int accountId) {
        AccountEntity account = accountRepository.findAccountById(accountId);
        UserEntity user = userRepository.findUserById(account.getUserId());
        double moneyAmount = account.getMoneyAmount();
        userRepository.removeAccountFromUser(user.getId(), account);
        accountRepository.removeAccount(account.getId());
        AccountEntity accountToTransferMoney = user.getAccountsList().getFirst();
        accountToTransferMoney.setMoneyAmount(accountToTransferMoney.getMoneyAmount() + moneyAmount);
        return account;
    }

    public AccountEntity depositAccount(int accountId, double moneyAmount) {
        if (moneyAmount <= 0) {
            throw new IllegalArgumentException("Amount cannot be 0 or less");
        }
        AccountEntity account = accountRepository.findAccountById(accountId);
        account.setMoneyAmount(account.getMoneyAmount() + moneyAmount);
        return account;
    }

    public AccountEntity withdrawAccount(int accountId, double moneyAmount) {
        AccountEntity account = accountRepository.findAccountById(accountId);
        if (moneyAmount <= 0) {
            throw new IllegalArgumentException("Amount cannot be 0 or less");
        }
        if (moneyAmount > account.getMoneyAmount()) {
            throw new IllegalArgumentException("Amount is not available. Available amount: %.2f".formatted(account.getMoneyAmount()));
        }
        account.setMoneyAmount(account.getMoneyAmount() - moneyAmount);
        return account;
    }

    public List<AccountEntity> transferAccount(int fromAccountId, int toAccountId, double moneyAmount) {
        double comissionPercent = transferCommission;
        AccountEntity from = accountRepository.findAccountById(fromAccountId);
        AccountEntity to = accountRepository.findAccountById(toAccountId);
        if (from.getUserId() == to.getUserId()) {
            comissionPercent = 0;
        }

        withdrawAccount(from.getId(), moneyAmount + (moneyAmount * comissionPercent));
        depositAccount(to.getId(), moneyAmount);

        return List.of(from, to);
    }
}
