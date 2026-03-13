package com.vault;

import java.util.Random;

public class PasswordGenerator {

    private static final String chars =
            "ABCDEFGHIJKLMNOPQRSTUVWXYZabcdefghijklmnopqrstuvwxyz0123456789@#$%";

    public static String generatePassword(int length) {

        Random rand = new Random();
        StringBuilder password = new StringBuilder();

        for(int i=0;i<length;i++) {
            password.append(chars.charAt(rand.nextInt(chars.length())));
        }

        return password.toString();
    }
}