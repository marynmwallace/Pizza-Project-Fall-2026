package org.example.model.databases;

// Loads the app's demo employee, customer, and inventory records from resources.
import org.example.model.Customer;
import org.example.model.Employee;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardOpenOption;
import java.util.ArrayList;
import java.util.Collections;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;

public final class Databases {
    private static final String DATA_PATH = "/org/example/model/databases/";
    private static final Map<String, Integer> inventory = new LinkedHashMap<>();
    private static final Map<String, Employee> employees = new LinkedHashMap<>();
    private static final Map<String, Customer> customers = new LinkedHashMap<>();

    static {
        loadRecords();
    }

    private Databases() { }

    private static void loadRecords() {
        try {
            readLines("inventory.txt", line -> {
                List<String> fields = parseCsv(line);
                if (fields.size() == 2) inventory.put(fields.get(0), Integer.parseInt(fields.get(1)));
            });
            readLines("employees.txt", line -> {
                List<String> fields = parseCsv(line);
                if (fields.size() >= 3) {
                    boolean admin = fields.size() >= 4 && Boolean.parseBoolean(fields.get(3));
                    Employee employee = new Employee(fields.get(0), fields.get(1), fields.get(2), admin);
                    employees.put(employee.getId(), employee);
                }
            });
            readLines("customers.txt", line -> {
                List<String> fields = parseCsv(line);
                if (fields.size() == 5) {
                    Customer customer = new Customer(fields.get(0), fields.get(1), fields.get(2),
                            fields.get(3), fields.get(4));
                    customers.put(normalizePhone(customer.getPhoneNumber()), customer);
                }
            });
        } catch (IOException | NumberFormatException exception) {
            throw new ExceptionInInitializerError(exception);
        }
    }

    private static void readLines(String fileName, LineReader reader) throws IOException {
        Path dataFile = dataDirectory().resolve(fileName);
        if (Files.isRegularFile(dataFile)) {
            try (BufferedReader input = Files.newBufferedReader(dataFile, StandardCharsets.UTF_8)) {
                readLines(input, reader);
            }
            return;
        }
        InputStream stream = Databases.class.getResourceAsStream(DATA_PATH + fileName);
        if (stream == null) throw new IOException("Missing database resource: " + fileName);
        try (BufferedReader input = new BufferedReader(new InputStreamReader(stream, StandardCharsets.UTF_8))) {
            readLines(input, reader);
        }
    }

    private static void readLines(BufferedReader input, LineReader reader) throws IOException {
        String line;
        while ((line = input.readLine()) != null) {
            if (!line.isBlank()) reader.read(line);
        }
    }

    private static Path dataDirectory() {
        Path projectData = Paths.get("src", "main", "resources", "org", "example", "model", "databases")
                .toAbsolutePath().normalize();
        if (Files.isDirectory(projectData)) return projectData;
        return Paths.get(System.getProperty("user.home"), ".momandpop-pizza", "database");
    }

    private static List<String> parseCsv(String line) {
        List<String> fields = new ArrayList<>();
        StringBuilder field = new StringBuilder();
        boolean quoted = false;
        for (int i = 0; i < line.length(); i++) {
            char current = line.charAt(i);
            if (current == '"') {
                if (quoted && i + 1 < line.length() && line.charAt(i + 1) == '"') {
                    field.append('"');
                    i++;
                } else {
                    quoted = !quoted;
                }
            } else if (current == ',' && !quoted) {
                fields.add(field.toString().trim());
                field.setLength(0);
            } else {
                field.append(current);
            }
        }
        fields.add(field.toString().trim());
        return fields;
    }

    private static String toCsv(String value) {
        String safe = value == null ? "" : value;
        if (safe.contains(",") || safe.contains("\"") || safe.contains("\n") || safe.contains("\r")) {
            return "\"" + safe.replace("\"", "\"\"") + "\"";
        }
        return safe;
    }

    private static void writeRows(String fileName, List<String> rows) {
        Path directory = dataDirectory();
        try {
            Files.createDirectories(directory);
            try (BufferedWriter output = Files.newBufferedWriter(directory.resolve(fileName), StandardCharsets.UTF_8,
                    StandardOpenOption.CREATE, StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.WRITE)) {
                for (String row : rows) {
                    output.write(row);
                    output.newLine();
                }
            }
        } catch (IOException exception) {
            throw new IllegalStateException("Unable to save " + fileName, exception);
        }
    }

    private static void saveEmployees() {
        List<String> rows = new ArrayList<>();
        for (Employee employee : employees.values()) {
            rows.add(String.join(", ", toCsv(employee.getId()), toCsv(employee.getPassword()),
                    toCsv(employee.getEmail()), Boolean.toString(employee.isAdmin())));
        }
        writeRows("employees.txt", rows);
    }

    private static void saveCustomers() {
        List<String> rows = new ArrayList<>();
        for (Customer customer : customers.values()) {
            rows.add(String.join(", ", toCsv(customer.getPhoneNumber()), toCsv(customer.getName()),
                    toCsv(customer.getAddress()), toCsv(customer.getClosestLandmark()),
                    toCsv(customer.getAccountType())));
        }
        writeRows("customers.txt", rows);
    }

    public static Customer findCustomerByPhone(String phoneNumber) {
        return customers.get(normalizePhone(phoneNumber));
    }

    public static boolean createCustomer(Customer customer) {
        String phone = normalizePhone(customer.getPhoneNumber());
        if (phone.length() != 10 || customers.containsKey(phone)) return false;
        customers.put(phone, customer);
        saveCustomers();
        return true;
    }

    public static String normalizePhone(String phoneNumber) {
        if (phoneNumber == null) return "";
        String digits = phoneNumber.replaceAll("\\D", "");
        return digits.length() == 11 && digits.startsWith("1") ? digits.substring(1) : digits;
    }

    public static boolean authenticateLogin(String id, String password) {
        Employee employee = employees.get(normalizeId(id));
        return employee != null && employee.getPassword().equals(password);
    }

    public static void createEmployee(Employee employee) {
        employees.put(normalizeId(employee.getId()), employee);
        saveEmployees();
    }

    public static boolean removeEmployee(String id) {
        Employee employee = employees.get(normalizeId(id));
        if (employee == null || employee.isAdmin()) return false;
        employees.remove(normalizeId(id));
        saveEmployees();
        return true;
    }

    public static Employee findEmployee(String id) {
        return employees.get(normalizeId(id));
    }

    public static boolean emailExists(String email) {
        String normalized = email == null ? "" : email.trim().toLowerCase();
        return employees.values().stream().anyMatch(employee -> employee.getEmail().equalsIgnoreCase(normalized));
    }

    public static void changePassword(String id, String newPassword) {
        Employee employee = employees.get(normalizeId(id));
        if (employee != null) {
            employee.setPassword(newPassword);
            saveEmployees();
        }
    }

    public static boolean isAdmin(String id) {
        Employee employee = findEmployee(id);
        return employee != null && employee.isAdmin();
    }

    public static boolean hasInventoryRecord(String name) {
        return inventory.containsKey(name);
    }

    public static boolean checkInStock(String name, int amount) {
        Integer available = inventory.get(name);
        return available == null || available >= amount;
    }

    public static void updateStock(String name, int modifier) {
        Integer available = inventory.get(name);
        if (available == null) return;
        int updated = available + modifier;
        if (updated < 0) throw new IllegalArgumentException("Inventory cannot become negative: " + name);
        inventory.put(name, updated);
    }

    public static Map<String, Employee> getEmployees() {
        return Collections.unmodifiableMap(employees);
    }

    public static Map<String, Customer> getCustomers() {
        return Collections.unmodifiableMap(customers);
    }

    private static String normalizeId(String id) {
        return id == null ? "" : id.trim();
    }

    @FunctionalInterface
    private interface LineReader {
        void read(String line);
    }
}
