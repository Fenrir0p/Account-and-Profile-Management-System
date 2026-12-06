package Account;

import Database.AccountInfos;
import Database.AccountStorage;
import PersonalDatas.PersonalInfo;

import java.util.ArrayList;
import java.util.Scanner;

public class AdminManagement {

    private final Scanner scan;

    public AdminManagement(Scanner scan) {
        this.scan = scan;
    }

    public void showMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Manage Users ===");
            System.out.println("1. List all users");
            System.out.println("2. Search for a user by Gmail");
            System.out.println("3. Back to Admin Dashboard");
            System.out.print("Choose: ");

            String choice = scan.nextLine();

            switch (choice) {
                case "1":
                    listUsers();
                    break;
                case "2":
                    searchUser();
                    break;
                case "3":
                    running = false;
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }

    public void listUsers() {
        AccountStorage.loadAccounts();
        ArrayList<PersonalInfo> users = AccountStorage.getUsers();

        if (users.isEmpty()) {
            System.out.println("No registered users found.");
            return;
        }

        System.out.println("\n=== Registered Users ===");

        for (PersonalInfo user : users) {
            AccountInfos.loadUserInfos(user);

            System.out.println("-------------------------");
            System.out.println("Gmail: " + user.getGmail());
            System.out.println("Username: " + display(user.getUsername()));
            System.out.println("Name: "
                    + display(user.getFirstName()) + " "
                    + display(user.getLastName()));
            System.out.println("Phone: " + display(user.getPhoneNumber()));
            System.out.println("Setup complete: " + user.isSetUpComplete());
        }
    }

    public void searchUser() {
        System.out.print("Enter the user's Gmail: ");
        String gmail = scan.nextLine().trim();

        AccountStorage.loadAccounts();
        PersonalInfo user = AccountStorage.findByGmail(gmail);

        if (user == null) {
            System.out.println("User not found.");
            return;
        }

        AccountInfos.loadUserInfos(user);

        System.out.println("\n=== User Record ===");
        System.out.println("Gmail: " + user.getGmail());
        System.out.println("Username: " + display(user.getUsername()));
        System.out.println("Name: "
                + display(user.getFirstName()) + " "
                + display(user.getLastName()));
        System.out.println("Phone: " + display(user.getPhoneNumber()));
        System.out.println("Setup complete: " + user.isSetUpComplete());
    }

    private String display(String value) {
        return value == null || value.isBlank() ? "(not set)" : value;
    }
}