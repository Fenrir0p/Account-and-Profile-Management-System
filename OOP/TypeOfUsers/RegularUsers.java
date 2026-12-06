package TypeOfUsers;

import java.util.Scanner;
import Account.Home;

public class RegularUsers extends Users {

    private Scanner scan;

    public RegularUsers(Scanner scan){
        this.scan = scan;
    }

    @Override
    public void login() {

        System.out.println("Regular User Login Successful");

    }

    @Override
    public void logout() {

        Home.Logout(scan);

    }

    @Override
    public void displayMenu() {

        Home.Dashboard(scan);

    }
}