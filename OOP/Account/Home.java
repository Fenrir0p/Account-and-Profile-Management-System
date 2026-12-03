package Account;
import java.util.Scanner;

public class Home {

    public static void Dashboard (Scanner scan){

        System.out.println("1. View Profile");
        System.out.println("6. Settings");
        System.out.println("7. Logout");

        System.out.print("Enter your choice: ");
        int choice = scan.nextInt();
        scan.nextLine();


        switch (choice){
                case 1:

                Accounts.ViewProfile(scan);

                break;

                case 2:

                break;

                case 3:

                break;

                default:{
                    System.out.println("Invalid choice");
                }
        }
    }
}
