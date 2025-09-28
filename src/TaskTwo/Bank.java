package TaskTwo;

import java.util.ArrayList;
import java.util.List;

class Bank<T extends Account> {
    private List<T> accounts = new ArrayList<>();
    public void addAccount(T account) {
        accounts.add(account);
    }

    public void showAccounts() {
        for (T acc : accounts) {
            System.out.println(acc.getAccountType() +
                    " | Номер: " + acc.getNumber() +
                    " | Баланс: " + acc.getBalance());
        }
    }
}