import service.BankSystem;

// Main starting point for the whole program.
public class Main {
    public static void main(String[] args) {
        BankSystem bankSystem = new BankSystem(); // Creates the main system object that runs the app.
        bankSystem.start(); // Starts the menu the user will see in the terminal.
    }
}
