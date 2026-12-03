package pages;

import databases.Databases;

import java.util.Scanner;

/**
 * The page where the current employee can view their account information and either log out or, with admin access, delete
 * the current account.
 * @author Maryn Wallace
 */
public class AccountInfoPage extends Page{
    private static String id;

    public AccountInfoPage() {

    }

    /**
     * Authenticate's the user's login.
     * @param id the employee id.
     * @param password the password the user is attempting to log in with.
     * @return whether the login attempt was successful (i.e. the id exists and the password matches the id).
     */
    public static boolean authenticate(String id, String password) {
        return Databases.authenticateLogin(id, password);
    }

    /**
     * Gives the current employee's name and id.
     * @return a concatenated String of the current employee's name and id.
     */
    public String getInfo() {
        return Databases.getEmployees().get(id).getName() + "\n" + id;
    }

    //All text output should be replaced with GUI stuff

    /**
     * Confirms whether the user would like to delete the current logged-in account, then requires the credentials of an
     * administrator to be entered before it deletes the account.
     * @return whether the account was deleted.
     */
    public boolean deleteAccount() {
        Scanner scanner = new Scanner(System.in);
        String input;
        boolean wantsToDelete = true;

        while (wantsToDelete) {
            System.out.println("Are you sure you want to delete? (Y/N)");
            input = scanner.nextLine();

            if(input.equalsIgnoreCase("Y")) {
                System.out.println("Enter admin id and password, separated by a single space, to log in. For example:");
                System.out.println("000001 password");

                input = scanner.nextLine();
                String[] credentials = input.split(" ");
                if (credentials.length == 2 && authenticateAdmin(credentials[0], credentials[1])) {
                    Databases.removeEmployee(id);
                    id = null;
                    System.out.println("Account deleted.");
                    return true;
                }
                else {
                    System.out.println("Incorrect id or password.");
                }
            }
            else {
                wantsToDelete = false;
            }
        }
        return false;
    }

    /**
     * Sets the current employee to null when the user logs out.
     */
    public void logout() {
        this.id = null;
    }

    /**
     * Authenticates the user's login and whether they have admin privileges.
     * @param id
     * @param password
     * @return
     */
    private boolean authenticateAdmin(String id, String password) {
        return Databases.isAdmin(id) && Databases.authenticateLogin(id, password);
    }

    /**
     * Returns the id of the current user.
     * @return the user's employee id.
     */
    public static String getId() {
        return id;
    }

    /**
     * Sets the user id.
     * @param id to be set to.
     */
    public static void setId(String id) {
        AccountInfoPage.id = id;
    }
}
