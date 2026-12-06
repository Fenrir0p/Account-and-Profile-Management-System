package Database;

import PersonalDatas.PersonalInfo;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.FileReader;
import java.io.FileWriter;
import java.io.IOException;
import java.util.ArrayList;

public class AccountStorage {

    private static final String FILE = "account.txt";

    public static ArrayList<PersonalInfo> users = new ArrayList<>();

    // Adds or updates an account, then saves the whole list.
    public static void saveAccount(PersonalInfo user) {
        PersonalInfo existing = findByGmail(user.getGmail());

        if (existing == null) {
            users.add(user);
        } else {
            existing.setPassword(user.getPassword());
        }

        saveAllAccounts();
    }

    private static void saveAllAccounts() {
        try (BufferedWriter writer =
                     new BufferedWriter(new FileWriter(FILE))) {

            for (PersonalInfo user : users) {
                writer.write(user.getGmail());
                writer.newLine();
                writer.write(user.getPassword());
                writer.newLine();
            }

        } catch (IOException e) {
            System.out.println("Error saving accounts: " + e.getMessage());
        }
    }

    // Call this once when the program starts, before sign-in or sign-up.
    public static void loadAccounts() {
        users.clear();

        try (BufferedReader reader =
                     new BufferedReader(new FileReader(FILE))) {

            String gmail;

            while ((gmail = reader.readLine()) != null) {
                String password = reader.readLine();

                if (password == null) {
                    System.out.println("An account record is incomplete.");
                    break;
                }

                users.add(new PersonalInfo(gmail, password));
            }

        } catch (IOException e) {
            // The file may not exist before the first account is created.
        }
    }

    public static PersonalInfo findByGmail(String gmail) {
        if (gmail == null) {
            return null;
        }

        for (PersonalInfo user : users) {
            if (gmail.equalsIgnoreCase(user.getGmail())) {
                return user;
            }
        }

        return null;
    }

    public static ArrayList<PersonalInfo> getUsers() {
        return users;
    }

    public static PersonalInfo loadAccount() {
        return null;
    }
}