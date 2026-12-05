package org.example.model;

// Keeps the current selection and order state between screens.

public class Session {
    public static MenuItem selectedItem;
    public static String nav = "home";
    public static String id;
    public static String adminAccessId;
    public static String email;
    public static String resetEmployeeId;
    public static String verificationCode;
    public static Order draftOrder;
    public static Order lastOrder;

    public static void commitDraftOrder() {
        lastOrder = draftOrder;
        draftOrder = null;
        Cart.clear();
    }
}
