package org.example.model;

// Keeps demo account passwords and Employee ID lookups in memory.

import org.example.model.databases.Databases;

public class Users {
    public static String normalize(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }

    public static boolean isAcceptable(String value) {
        return value != null && value.trim().length() >= 8;
    }

    public static String normalizeEmployeeId(String employeeId) {
        return employeeId == null ? "" : employeeId.trim();
    }

    public static boolean isAcceptableID(String value) {
        return value != null && value.trim().matches("\\d{6,}");
    }

    public static boolean isAcceptableEmail(String value) {
        String email = normalize(value);
        return email.length() >= 8 && email.matches("[^@\\s]+@[^@\\s]+\\.[^@\\s]+");
    }

    public static boolean exists(String employeeId) {
        return Databases.findEmployee(normalizeEmployeeId(employeeId)) != null;
    }

    public static boolean employeeIdExists(String employeeId) {
        return exists(employeeId);
    }

    public static String emailForEmployeeId(String employeeId) {
        Employee employee = Databases.findEmployee(normalizeEmployeeId(employeeId));
        return employee == null ? null : employee.getEmail();
    }

    public static boolean emailExists(String email) {
        return Databases.emailExists(normalize(email));
    }

    public static void register(String employeeId, String password, String email) {
        Databases.createEmployee(new Employee(normalizeEmployeeId(employeeId), password, normalize(email)));
    }

    public static boolean check(String employeeId, String password) {
        return Databases.authenticateLogin(normalizeEmployeeId(employeeId), password);
    }

    public static void updatePassword(String employeeId, String password) {
        Databases.changePassword(normalizeEmployeeId(employeeId), password);
    }
}
