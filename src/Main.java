import util.BankMenu;
import manager.ClientManager;
import manager.AccountManager;
import util.Operation;

public class Main {
    public static void main(String[] args) {
        ClientManager clientProcess = new ClientManager();
        clientProcess.loadFromFile("clients.txt");
        AccountManager accountProcess = new AccountManager(clientProcess);
        accountProcess.loadFromFile("accounts.txt");
        Operation operation = new Operation();
        BankMenu menu = new BankMenu(clientProcess, accountProcess, operation);
        menu.start();
    }
}
