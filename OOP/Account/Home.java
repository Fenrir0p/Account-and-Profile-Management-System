package Account;
import Authentication.SignIn;
import Inputs.Input;
import java.util.Scanner;

public class Home {

    public static void Dashboard (Scanner scan){

        System.out.println("1. View Profile");
        System.out.println("7. Logout");

        System.out.print("Enter your choice: ");
        int choice = scan.nextInt();
        scan.nextLine();


        switch (choice){
                case 1:
                    Accounts.ViewProfile(scan);
                break;

                case 2:
                    Logout(scan);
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
