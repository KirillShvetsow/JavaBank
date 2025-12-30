package manager;

import model.Client;


import java.io.*;
import java.util.ArrayList;
import java.util.List;

public class ClientManager {
    private List<Client> clients = new ArrayList<>();

    public void addClient(Client client) {
        clients.add(client);
    }

    public void removeClient(Client client) {
        clients.remove(client);
    }

    public List<Client> findByLastName(String lastName) {
        return clients.stream().filter(c -> c.getLastName().equalsIgnoreCase(lastName)).toList();
    }

    public List<Client> getAllClients() {
        return clients;
    }

    public void loadFromFile(String fileName) {
        try (BufferedReader reader = new BufferedReader(new FileReader(fileName))) {
            String line;
            while ((line = reader.readLine()) != null) {
                String[] parts = line.split(";");
                int id = Integer.parseInt(parts[0]);
                String lastName = parts[1];
                String phone = parts[2];
                clients.add(new Client(id, lastName, phone));
            }
        } catch (IOException e) {
            System.out.println("Ошибка при чтении файла клиентов: " + e.getMessage());
        }
    }

    public void saveToFile(String fileName) {
        try (BufferedWriter writer = new BufferedWriter(new FileWriter(fileName))) {
            for (Client client : clients) {
                writer.write(client.getId() + ";" + client.getLastName() + ";" + client.getPhone());
                writer.newLine();
            }
        } catch (IOException e) {
            System.out.println("Ошибка при записи файла клиентов: " + e.getMessage());
        }
    }
}
