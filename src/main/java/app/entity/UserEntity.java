package app.entity;

import java.util.ArrayList;
import java.util.List;
import java.util.Objects;

public class UserEntity {
    private final int id;
    private final String login;
    private final List<AccountEntity> accountsList;

    public UserEntity(int id, String login) {
        this.id = id;
        this.login = login;
        this.accountsList = new ArrayList<>();
    }

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        UserEntity user = (UserEntity) o;
        return id == user.id && Objects.equals(login, user.login) && Objects.equals(accountsList, user.accountsList);
    }

    @Override
    public int hashCode() {
        return Objects.hash(id, login, accountsList);
    }

    @Override
    public String toString() {
        return "User{" +
                "id=" + id +
                ", login='" + login + '\'' +
                ", accountsList=" + accountsList +
                '}';
    }

    public int getId() {
        return id;
    }

    public String getLogin() {
        return login;
    }

    public List<AccountEntity> getAccountsList() {
        return accountsList;
    }

    public void addAccount(AccountEntity account) {
        accountsList.add(account);
    }

    public void removeAccount(AccountEntity account) {
        accountsList.remove(account);
    }
}
