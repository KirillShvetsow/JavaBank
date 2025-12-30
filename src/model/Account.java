package model;

import exception.InsufficientFundsException;

public class Account {
    private int id;
    private int clientId;
    private double balance;

    public Account(int id, int clientId, double balance) {
        this.id = id;
        this.clientId = clientId;
        this.balance = balance;
    }

    public int getId() {
        return id;
    }

    public int getClientId() {
        return clientId;
    }

    public double getBalance() {
        return balance;
    }

    public void setBalance(double balance) {
        this.balance = balance;
    }

    @Override
    public String toString() {
        return "Account{" +
                "id=" + id +
                ", balance=" + balance +
                '}';
    }
}

