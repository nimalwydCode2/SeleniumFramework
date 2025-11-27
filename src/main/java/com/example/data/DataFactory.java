package com.example.data;

import java.util.Random;

public class DataFactory {
    private static final Random rnd = new Random();

    public static String randomEmail() {
        return "user" + rnd.nextInt(10000) + "@example.com";
    }

    public static String randomString(int len) {
        StringBuilder sb = new StringBuilder();
        String chars = "abcdefghijklmnopqrstuvwxyz";
        for (int i = 0; i < len; i++) {
            sb.append(chars.charAt(rnd.nextInt(chars.length())));
        }
        return sb.toString();
    }
}
