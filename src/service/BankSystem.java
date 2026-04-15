package service;

import java.util.List;
import java.util.Scanner;
import model.UserAccount;

// This class controls the menus the user sees and connects all the other classes together.
public class BankSystem {
    private Scanner scanner;
    private FileService fileService;
    private BankService bankService;
    private List<UserAccount> accounts;

    public BankSystem() {
        scanner = new Scanner(System.in); // Reads what the user types.
        fileService = new FileService(); // Handles saving and loading.
        accounts = fileService.loadAccounts(); // Loads old accounts when the app starts.
        bankService = new BankService(accounts); // Handles the bank actions.
    }

    // Starts the main front menu.
    public void start() {
        boolean running = true;

        while (running) {
            System.out.println("\n===== BANK ACCOUNT MANAGEMENT SYSTEM =====");
            System.out.println("1. Login");
            System.out.println("2. Create New Account");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    handleUserLogin();
                    break;
                case 2:
                    handleCreateAccount();
                    break;
                case 3:
                    handleAdminLogin();
                    break;
                case 4:
                    fileService.saveAccounts(accounts); // Saves all data before exiting.
                    System.out.println("Thank you for using the system.");
                    running = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }

        scanner.close();
    }

    // Handles creating a new user account.
    private void handleCreateAccount() {
        System.out.println("\n===== CREATE NEW ACCOUNT =====");
        System.out.print("Enter a username: ");
        String username = scanner.nextLine();

        System.out.print("Enter a password: ");
        String password = scanner.nextLine();

        UserAccount newAccount = bankService.createAccount(username, password);

        if (newAccount == null) {
            System.out.println("That username already exists. Try another one.");
        } else {
            fileService.saveAccounts(accounts); // Saves the new account right away.
            System.out.println("Account created successfully.");
            System.out.println("Your account number is: " + newAccount.getAccountNumber());
            System.out.println("You can now log in.");
        }
    }

    // Handles normal user login.
    private void handleUserLogin() {
        System.out.println("\n===== USER LOGIN =====");
        System.out.print("Username: ");
        String username = scanner.nextLine();

        System.out.print("Password: ");
        String password = scanner.nextLine();

        UserAccount loggedInUser = bankService.loginUser(username, password);

        if (loggedInUser == null) {
            System.out.println("Wrong username or password.");
        } else {
            userMenu(loggedInUser);
        }
    }

    // Handles admin login.
    private void handleAdminLogin() {
        System.out.println("\n===== ADMIN LOGIN =====");
        System.out.print("Admin Username: ");
        String username = scanner.nextLine();

        System.out.print("Admin Password: ");
        String password = scanner.nextLine();

        if (bankService.loginAdmin(username, password)) {
            adminMenu();
        } else {
            System.out.println("Wrong admin login.");
        }
    }

    // Shows the normal user menu after a user logs in.
    private void userMenu(UserAccount user) {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n===== USER DASHBOARD =====");
            System.out.println("Welcome, " + user.getUsername());
            System.out.println("Account Number: " + user.getAccountNumber());
            System.out.println("Current Balance: $" + String.format("%.2f", user.getBalance()));
            System.out.println("1. Deposit Money");
            System.out.println("2. Withdraw Money");
            System.out.println("3. Transfer Money");
            System.out.println("4. View Balance");
            System.out.println("5. Log Out");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    depositMoney(user);
                    break;
                case 2:
                    withdrawMoney(user);
                    break;
                case 3:
                    transferMoney(user);
                    break;
                case 4:
                    System.out.println("Your current balance is: $" + String.format("%.2f", user.getBalance()));
                    break;
                case 5:
                    fileService.saveAccounts(accounts); // Saves changes before logout.
                    System.out.println("Logged out successfully.");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Shows the admin menu after admin logs in.
    private void adminMenu() {
        boolean loggedIn = true;

        while (loggedIn) {
            System.out.println("\n===== ADMIN DASHBOARD =====");
            System.out.println("1. View All Accounts");
            System.out.println("2. Deposit Into Any Account");
            System.out.println("3. Withdraw From Any Account");
            System.out.println("4. Transfer Between Any Two Accounts");
            System.out.println("5. Search Account By Account Number");
            System.out.println("6. Save Data");
            System.out.println("7. Log Out");
            System.out.print("Choose an option: ");

            int choice = readInt();

            switch (choice) {
                case 1:
                    viewAllAccounts();
                    break;
                case 2:
                    adminDeposit();
                    break;
                case 3:
                    adminWithdraw();
                    break;
                case 4:
                    adminTransfer();
                    break;
                case 5:
                    searchAccount();
                    break;
                case 6:
                    fileService.saveAccounts(accounts);
                    System.out.println("Data saved successfully.");
                    break;
                case 7:
                    fileService.saveAccounts(accounts);
                    System.out.println("Admin logged out successfully.");
                    loggedIn = false;
                    break;
                default:
                    System.out.println("Invalid option. Try again.");
            }
        }
    }

    // Lets a normal user deposit money.
    private void depositMoney(UserAccount user) {
        System.out.print("Enter amount to deposit: ");
        double amount = readDouble();

        if (bankService.deposit(user, amount)) {
            fileService.saveAccounts(accounts);
            System.out.println("Deposit successful.");
            System.out.println("New balance: $" + String.format("%.2f", user.getBalance()));
        } else {
            System.out.println("Deposit failed. Enter a valid amount.");
        }
    }

    // Lets a normal user withdraw money.
    private void withdrawMoney(UserAccount user) {
        System.out.print("Enter amount to withdraw: ");
        double amount = readDouble();

        if (bankService.withdraw(user, amount)) {
            fileService.saveAccounts(accounts);
            System.out.println("Withdraw successful.");
            System.out.println("New balance: $" + String.format("%.2f", user.getBalance()));
        } else {
            System.out.println("Withdraw failed. Check your amount and balance.");
        }
    }

    // Lets a normal user transfer money to another account.
    private void transferMoney(UserAccount user) {
        System.out.print("Enter target account number: ");
        String targetAccountNumber = scanner.nextLine();

        System.out.print("Enter amount to transfer: ");
        double amount = readDouble();

        if (bankService.transfer(user, targetAccountNumber, amount)) {
            fileService.saveAccounts(accounts);
            System.out.println("Transfer successful.");
            System.out.println("Your new balance: $" + String.format("%.2f", user.getBalance()));
        } else {
            System.out.println("Transfer failed. Check account number, amount, or balance.");
        }
    }

    // Lets admin see every saved account and all login details.
    private void viewAllAccounts() {
        System.out.println("\n===== ALL SAVED ACCOUNTS =====");

        if (accounts.isEmpty()) {
            System.out.println("No accounts found.");
            return;
        }

        for (UserAccount account : accounts) {
            System.out.println(account);
        }
    }

    // Lets admin deposit into any account.
    private void adminDeposit() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        UserAccount account = bankService.findByAccountNumber(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter amount to deposit: ");
        double amount = readDouble();

        if (bankService.deposit(account, amount)) {
            fileService.saveAccounts(accounts);
            System.out.println("Deposit successful.");
            System.out.println("New balance: $" + String.format("%.2f", account.getBalance()));
        } else {
            System.out.println("Deposit failed.");
        }
    }

    // Lets admin withdraw from any account.
    private void adminWithdraw() {
        System.out.print("Enter account number: ");
        String accountNumber = scanner.nextLine();

        UserAccount account = bankService.findByAccountNumber(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
            return;
        }

        System.out.print("Enter amount to withdraw: ");
        double amount = readDouble();

        if (bankService.withdraw(account, amount)) {
            fileService.saveAccounts(accounts);
            System.out.println("Withdraw successful.");
            System.out.println("New balance: $" + String.format("%.2f", account.getBalance()));
        } else {
            System.out.println("Withdraw failed.");
        }
    }

    // Lets admin move money between any two accounts.
    private void adminTransfer() {
        System.out.print("Enter sender account number: ");
        String fromAccount = scanner.nextLine();

        System.out.print("Enter receiver account number: ");
        String toAccount = scanner.nextLine();

        System.out.print("Enter amount to transfer: ");
        double amount = readDouble();

        if (bankService.adminTransfer(fromAccount, toAccount, amount)) {
            fileService.saveAccounts(accounts);
            System.out.println("Admin transfer successful.");
        } else {
            System.out.println("Admin transfer failed.");
        }
    }

    // Lets admin search for one account using the account number.
    private void searchAccount() {
        System.out.print("Enter account number to search: ");
        String accountNumber = scanner.nextLine();

        UserAccount account = bankService.findByAccountNumber(accountNumber);

        if (account == null) {
            System.out.println("Account not found.");
        } else {
            System.out.println(account);
        }
    }

    // Reads a whole number safely so the program does not crash on bad input.
    private int readInt() {
        while (true) {
            try {
                int value = Integer.parseInt(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid whole number: ");
            }
        }
    }

    // Reads a decimal number safely so the program does not crash on bad input.
    private double readDouble() {
        while (true) {
            try {
                double value = Double.parseDouble(scanner.nextLine());
                return value;
            } catch (NumberFormatException e) {
                System.out.print("Please enter a valid number: ");
            }
        }
    }
}
