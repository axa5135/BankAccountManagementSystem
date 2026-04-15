package service;

import java.util.List;
import model.UserAccount;

// This class handles the real banking work like login, create account, deposit, withdraw, and transfer.
public class BankService {
    private List<UserAccount> accounts;

    public BankService(List<UserAccount> accounts) {
        this.accounts = accounts;
    }

    // Creates a new user account if the username is not already taken.
    public UserAccount createAccount(String username, String password) {
        if (findByUsername(username) != null) {
            return null; // Null here means the username already exists.
        }

        String accountNumber = AccountNumberGenerator.generateNextAccountNumber(accounts);
        UserAccount newAccount = new UserAccount(accountNumber, username, password, 0.0);
        accounts.add(newAccount);
        return newAccount;
    }

    // Checks a normal user login.
    public UserAccount loginUser(String username, String password) {
        for (UserAccount account : accounts) {
            if (account.getUsername().equals(username) && account.getPassword().equals(password)) {
                return account;
            }
        }
        return null;
    }

    // Checks the admin login using the fixed admin username and password.
    public boolean loginAdmin(String username, String password) {
        return username.equals("admin") && password.equals("wedabest");
    }

    // Adds money into a chosen account.
    public boolean deposit(UserAccount account, double amount) {
        if (amount <= 0) {
            return false;
        }
        account.deposit(amount);
        return true;
    }

    // Takes money out from a chosen account.
    public boolean withdraw(UserAccount account, double amount) {
        if (amount <= 0) {
            return false;
        }
        return account.withdraw(amount);
    }

    // Sends money from one account to another using account number.
    public boolean transfer(UserAccount sender, String targetAccountNumber, double amount) {
        if (amount <= 0) {
            return false;
        }

        UserAccount receiver = findByAccountNumber(targetAccountNumber);

        if (receiver == null) {
            return false;
        }

        if (sender.getAccountNumber().equals(receiver.getAccountNumber())) {
            return false;
        }

        if (!sender.withdraw(amount)) {
            return false;
        }

        receiver.deposit(amount);
        return true;
    }

    // Admin version of transfer so admin can move money between any two accounts.
    public boolean adminTransfer(String fromAccountNumber, String toAccountNumber, double amount) {
        if (amount <= 0) {
            return false;
        }

        UserAccount sender = findByAccountNumber(fromAccountNumber);
        UserAccount receiver = findByAccountNumber(toAccountNumber);

        if (sender == null || receiver == null) {
            return false;
        }

        if (sender.getAccountNumber().equals(receiver.getAccountNumber())) {
            return false;
        }

        if (!sender.withdraw(amount)) {
            return false;
        }

        receiver.deposit(amount);
        return true;
    }

    // Finds an account by username.
    public UserAccount findByUsername(String username) {
        for (UserAccount account : accounts) {
            if (account.getUsername().equals(username)) {
                return account;
            }
        }
        return null;
    }

    // Finds an account by account number.
    public UserAccount findByAccountNumber(String accountNumber) {
        for (UserAccount account : accounts) {
            if (account.getAccountNumber().equalsIgnoreCase(accountNumber)) {
                return account;
            }
        }
        return null;
    }

    // Gives back all saved user accounts.
    public List<UserAccount> getAllAccounts() {
        return accounts;
    }
}
