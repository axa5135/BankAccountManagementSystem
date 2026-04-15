package model;

import java.io.Serializable;

// This class stores one user's full banking and login information.
public class UserAccount implements Serializable {
    private String accountNumber;
    private String username;
    private String password;
    private double balance;

    public UserAccount(String accountNumber, String username, String password, double balance) {
        this.accountNumber = accountNumber;
        this.username = username;
        this.password = password;
        this.balance = balance;
    }

    // Gives back the account number for this user.
    public String getAccountNumber() {
        return accountNumber;
    }

    // Gives back the username for this user.
    public String getUsername() {
        return username;
    }

    // Gives back the password for this user.
    public String getPassword() {
        return password;
    }

    // Gives back the current money in the account.
    public double getBalance() {
        return balance;
    }

    // Changes the account balance to a new amount.
    public void setBalance(double balance) {
        this.balance = balance;
    }

    // Adds money into this account.
    public void deposit(double amount) {
        balance += amount;
    }

    // Takes money out of this account.
    public boolean withdraw(double amount) {
        if (amount > balance) {
            return false;
        }
        balance -= amount;
        return true;
    }

    // Simple text used when showing all users to the admin.
    @Override
    public String toString() {
        return "Account Number: " + accountNumber +
               ", Username: " + username +
               ", Password: " + password +
               ", Balance: $" + String.format("%.2f", balance);
    }
}
