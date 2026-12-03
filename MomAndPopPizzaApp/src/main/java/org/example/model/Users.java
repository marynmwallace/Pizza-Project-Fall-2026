package org.example.model;

import org.example.model.databases.Databases;

public class Users {
    public static String normalize(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }

    public static boolean isAcceptableID(String value) {
        return value != null && value.trim().length() >= 6 && value.matches("-?\\d+(\\.\\d+)?"); //Last one checks if the string is a number
    }

    public static boolean isAcceptableEmail(String value) {
        return value != null && value.trim().length() >= 8;
    }

    public static boolean exists(String id) {
        return Databases.getEmployees().containsKey(id);
    }

    public static void register(String id, String password, String email) {
        Databases.getEmployees().put(id, new Employee(id, password, email));
    }

    public static boolean check(String id, String password) {
        if(!Databases.getEmployees().containsKey(id)) {
            return false;
        }
        else {
            String stored = Databases.getEmployees().get(id).getPassword();
            return stored != null && stored.equals(password);
        }
    }

    public static void updatePassword(String id, String password) {
        Databases.changePassword(id, password);
    }
}
