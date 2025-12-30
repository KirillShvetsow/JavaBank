package util;

import manager.AccountManager;
import manager.ClientManager;
import model.Client;
import model.Account;

import java.util.List;
import java.util.Scanner;

public class BankMenu {
    private ClientManager clientProcess;
    private AccountManager accountProcess;
    private Operation operation;
    private Scanner scanner;

    public BankMenu(ClientManager clientProcess, AccountManager accountProcess, Operation operation) {
        this.clientProcess = clientProcess;
        this.accountProcess = accountProcess;
        this.operation = operation;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        while (true) {
            System.out.println("\n=== МЕНЮ БАНКА ===");
            System.out.println("1. Добавить клиента");
            System.out.println("2. Изменить данные клиента");
            System.out.println("3. Удалить клиента");
            System.out.println("4. Открыть счёт");
            System.out.println("5. Закрыть счёт");
            System.out.println("6. Пополнить счёт");
            System.out.println("7. Снять средства");
            System.out.println("8. Перевести средства");
            System.out.println("9. Поиск клиента по фамилии");
            System.out.println("0. Выход");
            System.out.print("Выберите действие: ");

            int choice = scanner.nextInt();
            scanner.nextLine(); // очистка буфера

            switch (choice) {
                case 1 -> addClient();
                case 2 -> updateClient();
                case 3 -> removeClient();
                case 4 -> openAccount();
                case 5 -> closeAccount();
                case 6 -> deposit();
                case 7 -> withdraw();
                case 8 -> transfer();
                case 9 -> searchClient();
                case 0 -> {
                    System.out.println("Выход из программы...");
                    return;
                }
                default -> System.out.println("Неверный выбор!");
            }
        }
    }

    private void addClient() {
        int id = clientProcess.getAllClients().stream()
                .mapToInt(Client::getId)
                .max()
                .orElse(0) + 1;
        scanner.nextLine();
        System.out.print("Введите фамилию: ");
        String lastName = scanner.nextLine();
        System.out.print("Введите телефон: ");
        String phone = scanner.nextLine();

        clientProcess.addClient(new Client(id, lastName, phone));
        clientProcess.saveToFile("clients.txt");
        System.out.println("Клиент добавлен!");
    }

    private void updateClient() {
        System.out.print("Введите id клиента: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        List<Client> clients = clientProcess.getAllClients();
        for (Client c : clients) {
            if (c.getId() == id) {
                System.out.print("Введите новую фамилию: ");
                c.setLastName(scanner.nextLine());
                System.out.print("Введите новый телефон: ");
                c.setPhone(scanner.nextLine());
                clientProcess.saveToFile("clients.txt");
                System.out.println("Данные обновлены!");
                return;
            }
        }
        System.out.println("Клиент не найден!");
    }

    private void removeClient() {
        System.out.print("Введите id клиента: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        List<Account> accounts = accountProcess.getAllAccounts();
        boolean hasAccounts = accounts.stream().anyMatch(a -> a.getClientId() == id);
        if (hasAccounts) {
            System.out.println("Нельзя удалить клиента с открытыми счетами!");
            return;
        }
        clientProcess.getAllClients().removeIf(c -> c.getId() == id);
        clientProcess.saveToFile("clients.txt");
        System.out.println("Клиент удалён!");
    }

    private void openAccount() {
        int newAccountId = accountProcess.getAllAccounts().stream()
                .mapToInt(Account::getId)
                .max()
                .orElse(0) + 1;

        System.out.print("Введите фамилию клиента: ");
        String lastName = scanner.nextLine();

        List<Client> clients = clientProcess.findByLastName(lastName);
        if (clients.isEmpty()) {
            System.out.println("Клиент не найден!");
            return;
        }
        Client client;
        if (clients.size() > 1) {
            System.out.println("Найдено несколько клиентов:");
            for (Client c : clients) {
                System.out.println("ID: " + c.getId() + " | " + c.getLastName() + " | Телефон: " + c.getPhone());
            }
            System.out.print("Введите id клиента: ");
            int clientId = scanner.nextInt();
            scanner.nextLine();
            client = clients.stream()
                    .filter(c -> c.getId() == clientId)
                    .findFirst()
                    .orElse(null);
            if (client == null) {
                System.out.println("Клиент с таким id не найден!");
                return;
            }
        } else {
            client = clients.get(0);
        }

        System.out.print("Введите начальный баланс: ");
        double balance = scanner.nextDouble();
        scanner.nextLine();

        accountProcess.addAccount(new Account(newAccountId, client.getId(), balance));
        accountProcess.saveToFile("accounts.txt");
        System.out.println("Счёт открыт! ID счёта: " + newAccountId);
    }


    private void closeAccount() {
        System.out.print("Введите id счёта: ");
        int id = scanner.nextInt();
        scanner.nextLine();
        List<Account> accounts = accountProcess.getAllAccounts();
        for (Account a : accounts) {
            if (a.getId() == id) {
                if (a.getBalance() == 0) {
                    accountProcess.removeAccount(a);
                    accountProcess.saveToFile("accounts.txt");
                    System.out.println("Счёт закрыт!");
                } else {
                    System.out.println("Счёт нельзя закрыть, баланс не равен 0!");
                }
                return;
            }
        }
        System.out.println("Счёт не найден!");
    }

    private void deposit() {
        System.out.print("Введите id счёта: ");
        int id = scanner.nextInt();
        System.out.print("Введите сумму: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        for (Account a : accountProcess.getAllAccounts()) {
            if (a.getId() == id) {
                operation.deposit(a, amount);
                accountProcess.saveToFile("accounts.txt");
                System.out.println("Баланс пополнен!");
                return;
            }
        }
        System.out.println("Счёт не найден!");
    }

    private void withdraw() {
        System.out.print("Введите id счёта: ");
        int id = scanner.nextInt();
        System.out.print("Введите сумму: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();
        for (Account a : accountProcess.getAllAccounts()) {
            if (a.getId() == id) {
                operation.withdraw(a, amount);
                accountProcess.saveToFile("accounts.txt");
                System.out.println("Средства сняты!");
                return;
            }
        }
        System.out.println("Счёт не найден!");
    }

    private void transfer() {
        System.out.print("Введите id счёта-отправителя: ");
        int fromId = scanner.nextInt();
        System.out.print("Введите id счёта-получателя: ");
        int toId = scanner.nextInt();
        System.out.print("Введите сумму: ");
        double amount = scanner.nextDouble();
        scanner.nextLine();

        Account from = null, to = null;
        for (Account a : accountProcess.getAllAccounts()) {
            if (a.getId() == fromId) from = a;
            if (a.getId() == toId) to = a;
        }
        if (from != null && to != null) {
            operation.transfer(from, to, amount);
            accountProcess.saveToFile("accounts.txt");
            System.out.println("Перевод выполнен!");
        } else {
            System.out.println("Счёт не найден!");
        }
    }

    private void searchClient() {
        System.out.print("Введите фамилию: ");
        String lastName = scanner.nextLine();
        List<Client> clients = clientProcess.findByLastName(lastName);
        if (clients.isEmpty()) {
            System.out.println("Клиент не найден!");
            return;
        }
        for (Client c : clients) {
            double totalBalance = accountProcess.getAllAccounts().stream()
                    .filter(a -> a.getClientId() == c.getId())
                    .mapToDouble(Account::getBalance)
                    .sum();
            System.out.println(c + " | Суммарный баланс: " + totalBalance);
        }
    }
}

