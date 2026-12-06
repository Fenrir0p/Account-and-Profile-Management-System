package Account;

import Authentication.SignIn;
import Database.AccountInfos;
import Database.AccountStorage;
import PersonalDatas.PersonalInfo;

import java.util.Scanner;

public class Accounts {

    public static void ViewProfile(Scanner scan){

        ProfileDetails(SignIn.currentUser, scan);

    }

    public static void ProfileDetails(PersonalInfo user, Scanner scan)
    {
        System.out.println("Profile Details");

        System.out.println("NickName: " + user.getUsername());

        System.out.println("First Name: " + user.getFirstName());

        System.out.println("Last Name: " + user.getLastName());

        System.out.println("Gmail: " + user.getGmail());

        System.out.println("Number: " + user.getPhoneNumber());

        System.out.println("Password:********* ");

        System.out.println("-------------------------------------");

        System.out.println("1. Edit Profile");
        System.out.println("2. Return To Home");

        System.out.print("Enter Choice: ");
        int choice = scan.nextInt();
        scan.nextLine();

        while (true){

            if (choice == 1 ){
                EditProfileChoice(scan,user);
            }else if(choice == 2){
                ReturnHomeChoice(scan);
            }else {
                System.out.println("Invalid Choice");
                return;
            }

        }

    }

    public static void EditProfileChoice(Scanner scan, PersonalInfo user){
        System.out.print("Edit Profile Details Type Yes or No: ");
        String answer = scan.nextLine().trim();

        if (answer.equalsIgnoreCase("yes")) {
            EditProfile(scan, user);
        } else if (answer.equalsIgnoreCase("no")) {
            System.out.println("Returning to profile.");
        } else {
            System.out.println("Please type Yes or No.");
        }
    }

    public static void ReturnHomeChoice(Scanner scan){
        System.out.println("Type 1 to Home: ");
        int Home = scan.nextInt();

        if(Home == 1 ){
            Account.Home.Dashboard(scan);
        }else {
            System.out.println("Invalid Input");
        }
    }

    public static void EditProfile(Scanner scan,
            PersonalInfo user) {

        while(true) {
            System.out.println("Edit Profile Details");

            System.out.println("1.Username: " + user.getUsername());
            System.out.println("2.First Name: " + user.getFirstName());
            System.out.println("3.Last Name:  " + user.getLastName());
            System.out.println("4.Gmail:  " + user.getGmail());
            System.out.println("5.Change Password: ");
            System.out.println("6.Back");

            System.out.print("Enter Your choice: ");
            int choice = scan.nextInt();
            scan.nextLine();

            switch (choice) {
                    case 1:
                        System.out.print("Enter new Username: ");
                        user.setUsername(scan.nextLine());
                        AccountInfos.saveUserInfos(user);
                    break;
                    case 2:
                         System.out.print("Enter new First Name: ");
                         user.setFirstName(scan.nextLine());
                         AccountInfos.saveUserInfos(user);
                    break;

                    case 3:
                        System.out.print("Enter last Name: ");
                        user.setLastName(scan.nextLine());
                        AccountInfos.saveUserInfos(user);
                    break;

                    case 4:
                        ChangeGmail(scan, user);
                    break;

                    case 5:
                        ChangePass(scan, user);
                    break;

                    case 6:
                        ProfileDetails(user, scan);
                        break;
                    case 7:

                    return;

                default: {
                    System.out.println("Default");
                }

                AccountInfos.saveUserInfos(user);
                System.out.println("Profile Updated!");

            }

        }

    }
    public static void ChangeGmail(Scanner scan, PersonalInfo user)
    {

        System.out.print("Current Gmail: ");
        String currentGmail = scan.nextLine();

        if(!currentGmail.equals(user.getGmail()))
        {
            System.out.println("Gmail do not match!");
            return;
        }

        System.out.print("New Gmail:");
        String newGmail = scan.nextLine();

        System.out.print("Confirm Gmail:");
        String confirmGmail = scan.nextLine();

        if(!confirmGmail.equals(newGmail)){
            System.out.println("Gmail do not match!");
            return;
        }
        user.setGmail(newGmail);

        AccountStorage.saveAccount(user);

        System.out.println("Gmail Updated!");
    }

    public static void ChangePass (Scanner scan, PersonalInfo user){

        System.out.println("Current Password: ");
        String password = scan.nextLine();

        if (!password.equals(user.getPassword())){
            System.out.println("Passwords don't match!");
            return;
        }

        System.out.println("New Password: ");
        String newPassword = scan.nextLine();

        System.out.println("Confirm Password: ");
        String confirmPassword = scan.nextLine();

        if (!newPassword.equals(confirmPassword)){
            System.out.println("Passwords don't match!");
            return;
        }

        user.setPassword(newPassword);

        AccountStorage.saveAccount(user);

        System.out.println("New Password Updated!");

    }
}
