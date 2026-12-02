import databases.Databases;
import pages.AccountInfoPage;
import pages.LoginPage;

import java.io.FileNotFoundException;
import java.util.Scanner;

//Temporary text UI for the login and account info to demonstrate roughly how those pages should function. These things are a pain to make.
public class Main {
    public static void main(String[] args) throws FileNotFoundException {
        Scanner scanner = new Scanner(System.in);
        Databases databases = new Databases();
        String input;
        LoginPage login = new LoginPage();
        AccountInfoPage accountInfoPage = new AccountInfoPage();
        String page = "login";
        String id;
        boolean finished = false;

        while (!finished) {
            //Login
            System.out.println("Mom & Pop Pizza");
            System.out.println("This is temporary so I don't think we have to test what happens if they don't enter both id and password -Maryn");
            while (!finished && page.equals("login")) {
                System.out.println("1. Create account     2. Forgot password     -1: Exit");
                System.out.println("Enter employee id and password, separated by a single space, to log in. For example:");
                System.out.println("000001 password");

                input = scanner.nextLine();
                switch (input) {
                    case "1": {
                        login.createAccount();
                        break;
                    }
                    case "2": {
                        login.changePassword();
                        break;
                    }
                    case "-1": {
                        finished = true;
                        break;
                    }
                    default: {
                        String[] credentials = input.split(" ");
                        if (credentials.length == 2 && login.authenticate(credentials[0], credentials[1])) {
                            page = "accountInfo";
                            id = credentials[0];
                            AccountInfoPage.setId(id);
                            System.out.println("Login successful. \n");
                        }
                        else {
                            System.out.println("Incorrect id or password.");
                        }
                    }
                }
            }
            //Account Info
            while (page.equals("accountInfo")) {
                System.out.println("Account Info:");
                System.out.println(accountInfoPage.getInfo());
                System.out.println("1. Log Out     2. Delete Account");

                input = scanner.nextLine();
                switch (input) {
                    case "1": {
                        accountInfoPage.logout();
                        break;
                    }
                    case "2": {
                        boolean accountDeleted = accountInfoPage.deleteAccount();
                        if (accountDeleted) {
                            page = "login";
                            id = null;
                        }
                        break;
                    }
                    default: {
                        System.out.println("Invalid input.");
                        break;
                    }
                }
                System.out.println("\n");
            }
        }
    }
}
