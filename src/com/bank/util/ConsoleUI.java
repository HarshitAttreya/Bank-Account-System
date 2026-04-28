package com.bank.util;

import java.util.Scanner;

public class ConsoleUI {

    private static final Scanner sc = new Scanner(System.in);

    public static void printBanner() {
        System.out.println("\n╔══════════════════════════════════════╗");
        System.out.println("║      JAVA BANK — WELCOME             ║");
        System.out.println("╚══════════════════════════════════════╝");
    }

    public static void printLine() {
        System.out.println("──────────────────────────────────────");
    }

    public static void printMenu(String title, String[] options) {
        printLine();
        System.out.println("  " + title);
        printLine();
        for (int i = 0; i < options.length; i++) {
            System.out.printf("  [%d] %s%n", i + 1, options[i]);
        }
        printLine();
        System.out.print("  Choice: ");
    }

    public static int readInt() {
        while (true) {
            try {
                return Integer.parseInt(sc.nextLine().trim());
            } catch (NumberFormatException e) {
                System.out.print("  Enter a valid number: ");
            }
        }
    }

    public static double readDouble(String prompt) {
        while (true) {
            System.out.print("  " + prompt);
            try {
                double val = Double.parseDouble(sc.nextLine().trim());
                if (val <= 0) { System.out.println("  Amount must be positive."); continue; }
                return val;
            } catch (NumberFormatException e) {
                System.out.println("  Enter a valid amount.");
            }
        }
    }

    public static String readLine(String prompt) {
        System.out.print("  " + prompt);
        return sc.nextLine().trim();
    }

    public static void success(String msg) { System.out.println("\n  ✔ " + msg); }
    public static void error(String msg)   { System.out.println("\n  ✘ " + msg); }
    public static void info(String msg)    { System.out.println("  → " + msg); }
}
