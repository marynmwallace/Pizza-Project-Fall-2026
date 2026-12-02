package elements;

/**
 * The class for employees of the pizza shop.
 * @author Maryn Wallace
 */
public class Employee {
    private String id;
    private String name;
    private String password;
    private String email;
    private boolean isAdmin = false;

    public Employee(String id, String name, String password, String email){
        this.id = id;
        this.name = name;
        this.password = password;
        this.email = email;
    }

    public Employee(String id, String name, String password, String email, boolean isAdmin){
        this.id = id;
        this.name = name;
        this.password = password;
        this.email = email;
        this.isAdmin = isAdmin;
    }

    /**
     * Returns the id of the employee.
     * @return the id of the employee.
     */
    public String getId() {
        return id;
    }

    /**
     * Returns the name of the employee.
     * @return the name of the employee.
     */
    public String getName() {
        return name;
    }

    /**
     * Returns the employee's password.
     * @return the employee's password.
     */
    public String getPassword() {
        return password;
    }

    /**
     * Sets the employee's password.
     * @param newPassword to be set to.
     */
    public void setPassword(String newPassword) {
        password = newPassword;
    }

    /**
     * Checks if the employee has administrator privileges.
     * @return true if the employee is an admin.
     */
    public boolean isAdmin() {
        return isAdmin;
    }
}
