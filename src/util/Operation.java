package util;

import exception.InsufficientFundsException;
import model.Account;

public class Operation {

    public void deposit(Account account, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма пополнения должна быть положительной");
        }
        account.setBalance(account.getBalance() + amount);
    }

    public void withdraw(Account account, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма снятия должна быть положительной");
        }
        if (account.getBalance() < amount) {
            throw new InsufficientFundsException("Недостаточно средств на счёте " + account.getId());
        }
        account.setBalance(account.getBalance() - amount);
    }

    public void transfer(Account from, Account to, double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Сумма перевода должна быть положительной");
        }
        double commission = amount * 0.05;
        double total = amount + commission;

        if (from.getBalance() < total) {
            throw new InsufficientFundsException("Недостаточно средств для перевода (с учётом комиссии)");
        }

        from.setBalance(from.getBalance() - total);
        to.setBalance(to.getBalance() + amount);
    }
}
