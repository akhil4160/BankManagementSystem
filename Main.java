import java.util.Scanner;

public class Main {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        Bank bank = new Bank();
        bank.loadFromFile();

        while (true) {
            System.out.println("\n===== BANK MENU =====");
            System.out.println("1. Create Account");
            System.out.println("2. Display Accounts");
            System.out.println("3. Search Account");
            System.out.println("4. Deposit Money");
            System.out.println("5. Withdraw Money");
            System.out.println("6. Transfer Money");
            System.out.println("7. Delete Account");
            System.out.println("8. Exit");

            System.out.print("Enter Choice: ");
            int choice = sc.nextInt();

            switch (choice) {

                case 1:
                    System.out.print("Enter Account Number: ");
                    int accountNumber = sc.nextInt();
                    sc.nextLine();

                    if (bank.searchAccount(accountNumber) != null) {
                        System.out.println("Account Number Already Exists");
                        break;
                    }

                    System.out.print("Enter Account Holder Name: ");
                    String accountHolderName = sc.nextLine();

                    System.out.print("Enter Initial Balance: ");
                    double balance = sc.nextDouble();

                    Account account = new Account(
                            accountNumber,
                            accountHolderName,
                            balance);

                    bank.createAccount(account);
                    bank.saveToFile();
                    bank.loadFromFile();

                    System.out.println("Account Created Successfully");
                    break;

                case 2:
                    bank.displayAccounts();
                    break;

                case 3:
                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    Account foundAccount = bank.searchAccount(accountNumber);

                    if (foundAccount != null) {
                        System.out.println(foundAccount);
                    } else {
                        System.out.println("Account Not Found");
                    }
                    break;

                case 4:
                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    double amount = sc.nextDouble();

                    if (bank.deposit(accountNumber, amount)) {
                        bank.saveToFile();
                        System.out.println("Deposit Successful");
                    } else {
                        System.out.println("Deposit Failed");
                    }
                    break;

                case 5:
                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    amount = sc.nextDouble();

                    if (bank.withdraw(accountNumber, amount)) {
                        bank.saveToFile();
                        System.out.println("Withdrawal Successful");
                    } else {
                        System.out.println("Withdrawal Failed");
                    }
                    break;

                case 6:
                    System.out.print("From Account Number: ");
                    int fromAccount = sc.nextInt();

                    System.out.print("To Account Number: ");
                    int toAccount = sc.nextInt();

                    System.out.print("Enter Amount: ");
                    amount = sc.nextDouble();

                    if (bank.transfer(
                            fromAccount,
                            toAccount,
                            amount)) {
                        bank.saveToFile();
                        System.out.println("Transfer Successful");
                    } else {
                        System.out.println("Transfer Failed");
                    }
                    break;

                case 7:
                    System.out.print("Enter Account Number: ");
                    accountNumber = sc.nextInt();

                    if (bank.deleteAccount(accountNumber)) {
                        bank.saveToFile();
                        System.out.println("Account Deleted Successfully");
                    } else {
                        System.out.println("Account Not Found");
                    }
                    break;

                case 8:
                    System.out.println("Thank You!");
                    return;

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}