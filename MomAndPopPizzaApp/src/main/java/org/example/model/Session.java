package org.example.model;

public class Session {
    public static MenuItem selectedItem;
    public static String nav = "home";
    public static String email;
    public static String resetEmail;
    public static String verificationCode;
    public static Order draftOrder;
    public static Order lastOrder;

    public static void commitDraftOrder() {
        lastOrder = draftOrder;
        draftOrder = null;
        Cart.clear();
    }
}
