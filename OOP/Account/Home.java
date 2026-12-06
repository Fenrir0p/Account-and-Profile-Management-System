package Account;
import Authentication.SignIn;
import Inputs.Input;
import java.util.Scanner;
import TypeOfUsers.RegularUsers;
import TypeOfUsers.Users;

public class Home {

    public static void Dashboard (Scanner scan) {

        System.out.println("1. View Profile");
        System.out.println("2. Logout");

        System.out.print("Enter your choice: ");
        int choice = scan.nextInt();
        scan.nextLine();


        switch (choice){
                case 1:
                    Accounts.ViewProfile(scan);
                break;

                case 2:
                    Users UserType = new RegularUsers(scan);
                    UserType.logout();
                break;

                default:{
                    System.out.println("Invalid choice");
                }
        }
    }

    public static void Logout (Scanner scan){

        System.out.println("Successfully Logged Out");

        SignIn.currentUser = null;

        Input.Menu(scan);
    }
}
