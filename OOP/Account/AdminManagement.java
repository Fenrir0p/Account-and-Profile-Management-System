package Account;

import Database.AccountStorage;
import PersonalDatas.PersonalInfo;
import java.util.ArrayList;

public class AdminManagement {

    public void manageUsers() {
        ArrayList<PersonalInfo> users = AccountStorage.getUsers();

        if (users.isEmpty()) {
            System.out.println("No user accounts are currently loaded.");
            return;
        }

        System.out.println("\n=== Registered Users ===");

        for (int i = 0; i < users.size(); i++) {
            PersonalInfo user = users.get(i);

            System.out.println("\nUser " + (i + 1));
            System.out.println("Gmail: " + user.getGmail());
            System.out.println("Setup complete: " + user.isSetUpComplete());

            // Add other profile fields when you confirm their getter names,
            // for example: getFirstName(), getLastName(), getPhoneNumber().
        }
    }

    public void reviewRecords() {
        manageUsers();
    }
}