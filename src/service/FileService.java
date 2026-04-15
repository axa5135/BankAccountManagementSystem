package service;

import java.io.*;
import java.util.ArrayList;
import java.util.List;
import model.UserAccount;

// This class saves all accounts to a file and loads them again later.
// That is what makes the data stay there after the program closes.
public class FileService {
    private static final String FILE_NAME = "bank_data.dat";

    // Loads saved account data from the file.
    @SuppressWarnings("unchecked")
    public List<UserAccount> loadAccounts() {
        File file = new File(FILE_NAME);

        if (!file.exists()) {
            return new ArrayList<>(); // If no file exists yet, start with an empty list.
        }

        try (ObjectInputStream input = new ObjectInputStream(new FileInputStream(file))) {
            return (List<UserAccount>) input.readObject();
        } catch (IOException | ClassNotFoundException e) {
            System.out.println("Could not load saved data. Starting fresh.");
            return new ArrayList<>();
        }
    }

    // Saves all accounts into the file.
    public void saveAccounts(List<UserAccount> accounts) {
        try (ObjectOutputStream output = new ObjectOutputStream(new FileOutputStream(FILE_NAME))) {
            output.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Could not save data.");
        }
    }
}
