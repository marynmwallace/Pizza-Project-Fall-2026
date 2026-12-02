package pages;

import databases.Databases;
import elements.Employee;

import java.util.Scanner;

/**
 * The page for the login screen.
 * @author Maryn Wallace
 */
public class LoginPage extends Page{
    public LoginPage() {

    }

    /**
     * Authenticate's the user's login.
     * @param id the employee id.
     * @param password the password the user is attempting to log in with.
     * @return whether the login attempt was successful (i.e. the id exists and the password matches the id).
     */
    public static boolean authenticate(String id, String password) {
        if (Databases.authenticateLogin(id, password)) {
            AccountInfoPage.setId(id);
            return true;
        }
        else return false;
    }

    //TODO: All text output should be replaced with GUI stuff
    /**
     * Allows the user to create an account.
     */
    public void createAccount() {
        Scanner scanner = new Scanner(System.in);
        String id;
        String name;
        String email;
        String password;
        boolean finished = false;

        System.out.println("Enter employee id:");
        id = scanner.nextLine();
        System.out.println("Enter name:");
        name = scanner.nextLine();
        System.out.println("Enter email:");
        email = scanner.nextLine();
        while(!finished) {
            System.out.println("Enter password:");
            password = scanner.nextLine();
            System.out.println("Confirm password:");
            if (scanner.nextLine().equals(password)) {
                System.out.println("Account created.");
                Employee employee = new Employee(id, name, password, email);
                Databases.createEmployee(employee);
                finished = true;
            }
            else {
                System.out.println("Passwords do not match.");
            }
        }
    }

    //TODO: All text output should be replaced with GUI stuff
    /**
     * Allows the user to change their password if they have forgotten it.
     */
    public void changePassword() {
        Scanner scanner = new Scanner(System.in);
        String id;
        boolean finished = false;
        String newPassword;

        while (!finished) {
            System.out.println("Enter your employee id:");
            id = scanner.nextLine();
            if(Databases.getEmployees().containsKey(id)) {
                System.out.println("Enter the 6-digit code sent to your email:"); //Always 123456
                if(scanner.nextLine().equals("123456")) {
                    while (!finished) {
                        System.out.println("Enter new password:");
                        newPassword = scanner.nextLine();
                        System.out.println("Confirm password:");
                        if (scanner.nextLine().equals(newPassword)) {
                            Databases.changePassword(id, newPassword);
                            System.out.println("Password changed.");
                            finished = true;
                        }
                        else {
                            System.out.println("Passwords do not match.");
                        }
                    }
                }
                else {
                    System.out.println("Incorrect code, try again.");
                }
            }
            else {
                System.out.println("Employee does not exist.");
                return;
            }
        }
    }
}
