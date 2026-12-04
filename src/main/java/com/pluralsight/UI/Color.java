package com.pluralsight.UI;

public class Color {
    private static final String GREEN = "\u001B[32m";
    private static final String RED = "\u001B[31m";
    private static final String RESET = "\u001B[0m";

    public static void printSuccess(String message) {
        printStatus(GREEN, message);
    }

    public static void printError(String message) {
        printStatus(RED, message);
    }

    private static void printStatus(String color, String message) {
        if (System.getenv("NO_COLOR") != null) {
            System.out.println(message);
            return;
        }

        System.out.println(color + message + RESET);
    }
}
