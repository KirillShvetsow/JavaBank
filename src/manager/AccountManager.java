package manager;

import model.Account;
import model.Client;

import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class AccountManager {
    private List<Account> accounts = new ArrayList<>();
    private ClientManager clientFileProcess; // ссылка на клиентов

    public AccountManager(ClientManager clientFileProcess) {
        this.clientFileProcess = clientFileProcess;
    }

    public void addAccount(Account account) {
        boolean clientExists = clientFileProcess.getAllClients().stream()
                .anyMatch(c -> c.getId() == account.getClientId());

        if (!clientExists) {
            throw new IllegalArgumentException("Клиент с id=" + account.getClientId() + " не найден");
        }
        accounts.add(account);
    }

    public void removeAccount(Account account) {
        accounts.remove(account);
    }

    public List<Account> getAllAccounts() {
        return accounts;
    }

    public void printAccountsByLastName(String lastName) {
        List<Client> clients = clientFileProcess.findByLastName(lastName);
        for (Client client : clients) {
            System.out.println("Счета клиента: " + client.getLastName());
            accounts.stream()
                    .filter(a -> a.getClientId() == client.getId())
                    .forEach(System.out::println);
        }
    }

    public void loadFromFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                int id = Integer.parseInt(parts[0]);
                int clientId = Integer.parseInt(parts[1]);
                double balance = Double.parseDouble(parts[2]);
                accounts.add(new Account(id, clientId, balance));
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла счетов: " + e.getMessage());
        }
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Account account : accounts) {
                writer.write(account.getId() + ";" + account.getClientId() + ";" + account.getBalance());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла счетов: " + e.getMessage());
        }
    }
}

