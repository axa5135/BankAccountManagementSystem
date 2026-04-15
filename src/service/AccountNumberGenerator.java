package service;

import java.util.List;
import model.UserAccount;

// This helper class creates the next account number like ACC1001, ACC1002, and so on.
public class AccountNumberGenerator {

    public static String generateNextAccountNumber(List<UserAccount> accounts) {
        int highestNumber = 1000; // Starts at 1000 so the first real user becomes ACC1001.

        for (UserAccount account : accounts) {
            String accNo = account.getAccountNumber();

            if (accNo != null && accNo.startsWith("ACC")) {
                try {
                    int numberPart = Integer.parseInt(accNo.substring(3));
                    if (numberPart > highestNumber) {
                        highestNumber = numberPart;
                    }
                } catch (NumberFormatException e) {
                    // If a bad account number exists, this skips it and keeps going.
                }
            }
        }

        return "ACC" + (highestNumber + 1);
    }
}
