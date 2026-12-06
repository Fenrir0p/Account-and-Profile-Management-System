package TypeOfUsers;

import Account.AdminManagement;
import java.util.Scanner;

public class AdminUsers extends Users {

    private final Scanner scan;
    private final AdminManagement adminManagement;

    public AdminUsers(Scanner scan) {
        this.scan = scan;
        this.adminManagement = new AdminManagement(scan);
    }

    @Override
    public void login() {
        System.out.println("Admin Login");
    }

    @Override
    public void logout() {
        System.out.println("Admin Logout");
    }

    @Override
    public void displayMenu() {
        boolean running = true;

        while (running) {
            System.out.println("\n=== Admin Dashboard ===");
            System.out.println("1. Manage Users");
            System.out.println("2. Review Records");
            System.out.println("3. Logout");
            System.out.print("Choose: ");

            String choice = scan.nextLine();

            switch (choice) {
                case "1":
                    adminManagement.showMenu();
                    break;
                case "2":
                    adminManagement.listUsers();
                    break;
                case "3":
                    running = false;
                    logout();
                    break;
                default:
                    System.out.println("Invalid choice.");
            }
        }
    }
}