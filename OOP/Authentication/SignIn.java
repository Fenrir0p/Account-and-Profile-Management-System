package Authentication;

import Database.AccountInfos;
import Database.AccountStorage;
import PersonalDatas.PersonalInfo;
import Setup.SettingUp;
import TypeOfUsers.AdminUsers;
import TypeOfUsers.RegularUsers;
import TypeOfUsers.Users;

import java.util.Scanner;

public class SignIn {

    public static PersonalInfo currentUser;

    public static void SignedIn(Scanner scan) {
        AccountStorage.loadAccounts();

        while (true) {
            System.out.print("Enter Gmail: ");
            String userInput = scan.nextLine().trim();

            System.out.print("Enter Password: ");
            String password = scan.nextLine();

            // Admins use predefined credentials and do not sign up.
            if (AdminAccount.matches(userInput, password)) {
                System.out.println("Welcome, Admin!");

                Users userType = new AdminUsers(scan);
                userType.login();
                userType.displayMenu();
                return;
            }

            // Find the regular account saved for this Gmail.
            PersonalInfo user = AccountStorage.findByGmail(userInput);

            if (user == null || !password.equals(user.getPassword())) {
                System.out.println("Invalid email or password.");
                continue;
            }

            currentUser = user;
            AccountInfos.loadUserInfos(currentUser);

            System.out.println("Welcome!");

            if (!currentUser.isSetUpComplete()) {
                SettingUp.SetUp(scan);
                AccountInfos.saveUserInfos(currentUser);
            }

            Users userType = new RegularUsers(scan);
            userType.login();
            userType.displayMenu();
            return;
        }
    }
}