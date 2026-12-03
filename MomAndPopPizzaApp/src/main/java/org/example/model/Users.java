package org.example.model;

import java.util.HashMap;
import java.util.Map;

public class Users {
    private static final Map<String, String> passwords = new HashMap<>();

    public static String normalize(String email) {
        return email == null ? "" : email.trim().toLowerCase();
    }

    public static boolean isAcceptable(String value) {
        return value != null && value.trim().length() >= 8;
    }

    public static boolean exists(String email) {
        return passwords.containsKey(normalize(email));
    }

    public static void register(String email, String password) {
        passwords.put(normalize(email), password);
    }

    public static boolean check(String email, String password) {
        String stored = passwords.get(normalize(email));
        return stored != null && stored.equals(password);
    }

    public static void updatePassword(String email, String password) {
        passwords.put(normalize(email), password);
    }
}
