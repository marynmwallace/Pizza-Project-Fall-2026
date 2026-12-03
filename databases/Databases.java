package databases;

import elements.Customer;
import elements.Employee;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.HashMap;
import java.util.Scanner;

/**
 * Databases is a class to simulate the databases that the program would draw from in real life.
 * @author Maryn Wallace
 */
public class Databases {
    private Scanner scanner;
    private File inventoryFile = new File("src/databases/inventory.txt");
    private static HashMap<String, Integer> inventory = new HashMap<>();
    private File employeesFile = new File("src/databases/employees.txt");
    private static HashMap<String, Employee> employees = new HashMap<>();
    private File customersFile = new File("src/databases/employees.txt");
    private static HashMap<String, Customer> customers = new HashMap<>();

    public Databases() throws FileNotFoundException {
        initializeDatabases();
    }

    /**
     * Sets up the HashMaps representing the databases so they can be used by the program.
     * @throws FileNotFoundException
     */
    private void initializeDatabases() throws FileNotFoundException{
        scanner = new Scanner(inventoryFile);
        while (scanner.hasNextLine()) {
            String[] newEntry = scanner.nextLine().split(", ");
            inventory.put(newEntry[0], Integer.parseInt(newEntry[1]));
        }
        scanner.close();

        scanner = new Scanner(employeesFile);
        while (scanner.hasNextLine()) {
            String[] newEntry = scanner.nextLine().split(", ");
            Employee newEmployee = new Employee(newEntry[0], newEntry[1], newEntry[2], newEntry[3], Boolean.parseBoolean(newEntry[4]));
            employees.put(newEntry[0], newEmployee);
        }
        scanner.close();

        scanner = new Scanner(customersFile);
        while (scanner.hasNextLine()) {
            String[] newEntry = scanner.nextLine().split(", ");
            Customer newCustomer = new Customer(newEntry[0], newEntry[1], newEntry[2], newEntry[3], newEntry[4]);
            customers.put(newEntry[0], newCustomer);
        }
        scanner.close();
    }

    //Inventory methods

    /**
     * Checks if the inventory has the given amount of the given item in stock;
     * @param name of the item to be checked.
     * @param amount to be checked.
     * @return true if the inventory has that amount or greater in stock.
     */
    public static boolean checkInStock(String name, int amount) {
        return inventory.get(name) >= amount;
    }

    /**
     * Updates the stock by the provided modifier.
     * @param name of the item to be updated.
     * @param modifier to update by. May be positive or negative.
     */
    public static void updateStock(String name, int modifier) {
        inventory.replace(name, inventory.get(name) + modifier);
    }

    //Employees methods
    /**
     * Checks to see first whether the given id is associated with an existing employee, then whether the given password
     * is correct for that employee.
     * @param id the employee id.
     * @param password the password the user is attempting to log in with.
     * @return whether the login attempt was successful (i.e. the id exists and the password matches the id).
     */
    public static boolean authenticateLogin(String id, String password) {
        if (employees.containsKey(id)) {
            if (employees.get(id).getPassword().equals(password)) {
                return true;
            }
        }
        return false;
    }

    /**
     * Creates a new employee in the record.
     * @param employee to be created.
     */
    public static void createEmployee(Employee employee) {
        employees.put(employee.getId(), employee);
    }

    /**
     * Removes an employee from the record.
     * @param id of the employee to be removed.
     */
    public static void removeEmployee(String id) {
        if(employees.containsKey(id)) {
            employees.remove(id);
        }
    }

    /**
     * Checks if the employee corresponding to the given id has administrator privileges.
     * @param id of the employee to be checked.
     * @return true if the employee is an administrator.
     */
    public static boolean isAdmin(String id) {
        return employees.get(id).isAdmin();
    }

    /**
     * Changes the password of the employee corresponding to the given id.
     * @param id of the employee.
     * @param newPassword to be set to.
     */
    public static void changePassword(String id, String newPassword) {
        employees.get(id).setPassword(newPassword);
    }

    //Customers methods

    /**
     * Adds a new customer to the customer record.
     * @param customer to be added.
     */
    public static void addCustomer(Customer customer) {
        customers.put(customer.getPhoneNumber(), customer);
    }

    /**
     * Returns the employees record.
     * @return the HashMap of employee ids (String) and employees (Employee).
     */
    public static HashMap<String, Employee> getEmployees() {
        return employees;
    }

    /**
     * Returns the customers record.
     * @return the HashMap of customer phone numbers (String) and customers (Customer)
     */
    public static HashMap<String, Customer> getCustomers() {
        return customers;
    }
}
