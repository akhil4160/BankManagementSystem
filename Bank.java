import java.util.ArrayList;
import java.io.PrintWriter;
import java.io.FileWriter;
import java.io.BufferedReader;
import java.io.FileReader;
import java.io.IOException;

public class Bank {

    private ArrayList<Account> accounts;

    public Bank() {
        accounts = new ArrayList<>();
    }

    public void createAccount(Account account) {
        accounts.add(account);
    }

    public Account searchAccount(int accountNumber) {
        for (Account account : accounts) {
            if (account.getAccountNumber() == accountNumber) {
                return account;
            }
        }
        return null;
    }

    public boolean deposit(int accountNumber, double amount) {
        Account account = searchAccount(accountNumber);

        if (account == null) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        account.setBalance(account.getBalance() + amount);
        return true;
    }

    public boolean withdraw(int accountNumber, double amount) {
        Account account = searchAccount(accountNumber);

        if (account == null) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (account.getBalance() < amount) {
            return false;
        }
        account.setBalance(account.getBalance() - amount);
        return true;
    }

    public boolean transfer(int fromAccount, int toAccount, double amount) {
        Account sender = searchAccount(fromAccount);
        Account receiver = searchAccount(toAccount);

        if (sender == null || receiver == null) {
            return false;
        }

        if (fromAccount == toAccount) {
            return false;
        }

        if (amount <= 0) {
            return false;
        }

        if (sender.getBalance() < amount) {
            return false;
        }

        sender.setBalance(sender.getBalance() - amount);
        receiver.setBalance(receiver.getBalance() + amount);

        return true;
    }

    public void displayAccounts() {
        if (accounts.isEmpty()) {
            System.out.println("No Accounts Available");
            return;
        }

        for (Account account : accounts) {
            System.out.println(account);
        }
    }

    public boolean deleteAccount(int accountNumber) {
        Account account = searchAccount(accountNumber);

        if (account == null) {
            return false;
        }

        accounts.remove(account);
        return true;
    }

    public void saveToFile() {
        try {
            PrintWriter pw = new PrintWriter(
                    new FileWriter("accounts.txt"));

            for (Account account : accounts) {

                pw.println(
                        account.getAccountNumber() + "," +
                                account.getAccountHolderName() + "," +
                                account.getBalance());
            }

            pw.close();

        } catch (IOException e) {
            System.out.println("Error Saving File");
        }
    }

    public void loadFromFile() {
        try {

            BufferedReader br = new BufferedReader(
                    new FileReader("accounts.txt"));

            String line;

            while ((line = br.readLine()) != null) {

                String[] data = line.split(",");

                int accountNumber = Integer.parseInt(data[0]);

                String accountHolderName = data[1];

                double balance = Double.parseDouble(data[2]);

                Account account = new Account(
                        accountNumber,
                        accountHolderName,
                        balance);

                accounts.add(account);
            }

            br.close();

        } catch (IOException e) {

        }
    }
}
