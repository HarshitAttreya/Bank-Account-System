package com.bank;

import com.bank.model.Account;
import com.bank.service.BankService;
import com.bank.util.ConsoleUI;

public class Main {

    private static final BankService bank = new BankService();

    public static void main(String[] args) {
        ConsoleUI.printBanner();
        while (true) {
            ConsoleUI.printMenu("MAIN MENU", new String[]{
                "Create New Account",
                "Login to Account",
                "Exit"
            });
            int choice = ConsoleUI.readInt();
            switch (choice) {
                case 1 -> createAccount();
                case 2 -> loginFlow();
                case 3 -> { System.out.println("\n  Goodbye! 👋\n"); System.exit(0); }
                default -> ConsoleUI.error("Invalid choice. Try again.");
            }
        }
    }

    // ─── Create Account ────────────────────────────────────────────────────────
    private static void createAccount() {
        ConsoleUI.printLine();
        System.out.println("  CREATE NEW ACCOUNT");
        ConsoleUI.printLine();

        String name = ConsoleUI.readLine("Full Name          : ");
        if (name.isEmpty()) { ConsoleUI.error("Name cannot be empty."); return; }

        String pin = ConsoleUI.readLine("Set 4-digit PIN    : ");
        if (!pin.matches("\\d{4}")) { ConsoleUI.error("PIN must be exactly 4 digits."); return; }

        double deposit = ConsoleUI.readDouble("Initial Deposit (₹): ");

        System.out.println("\n  Account Type:");
        System.out.println("  [1] Savings");
        System.out.println("  [2] Current");
        System.out.print("  Choice: ");
        String type = ConsoleUI.readInt() == 2 ? "CURRENT" : "SAVINGS";

        try {
            Account acc = bank.createAccount(name, pin, deposit, type);
            ConsoleUI.success("Account created successfully!");
            ConsoleUI.printLine();
            System.out.println(acc);
            ConsoleUI.printLine();
            System.out.println("  ⚠ Save your Account Number: " + acc.getAccountNumber());
        } catch (IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    // ─── Login Flow ────────────────────────────────────────────────────────────
    private static void loginFlow() {
        ConsoleUI.printLine();
        System.out.println("  LOGIN");
        ConsoleUI.printLine();

        String accNo = ConsoleUI.readLine("Account Number: ");
        String pin   = ConsoleUI.readLine("PIN           : ");

        try {
            Account acc = bank.login(accNo, pin);
            ConsoleUI.success("Login successful! Welcome, " + acc.getAccountHolderName());
            accountMenu(acc);
        } catch (IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    // ─── Account Dashboard ─────────────────────────────────────────────────────
    private static void accountMenu(Account acc) {
        while (true) {
            ConsoleUI.printMenu("ACCOUNT MENU — " + acc.getAccountHolderName(), new String[]{
                "Check Balance",
                "Deposit Money",
                "Withdraw Money",
                "Transfer Money",
                "View Transaction History",
                "Change PIN",
                "Logout"
            });
            int choice = ConsoleUI.readInt();
            switch (choice) {
                case 1 -> checkBalance(acc);
                case 2 -> deposit(acc);
                case 3 -> withdraw(acc);
                case 4 -> transfer(acc);
                case 5 -> viewHistory(acc);
                case 6 -> changePin(acc);
                case 7 -> { ConsoleUI.success("Logged out."); return; }
                default -> ConsoleUI.error("Invalid choice.");
            }
        }
    }

    private static void checkBalance(Account acc) {
        ConsoleUI.printLine();
        System.out.printf("  Account   : %s%n", acc.getAccountNumber());
        System.out.printf("  Holder    : %s%n", acc.getAccountHolderName());
        System.out.printf("  Type      : %s%n", acc.getAccountType());
        System.out.printf("  Balance   : ₹%.2f%n", acc.getBalance());
        ConsoleUI.printLine();
    }

    private static void deposit(Account acc) {
        double amount = ConsoleUI.readDouble("Enter deposit amount (₹): ");
        try {
            bank.deposit(acc, amount);
            ConsoleUI.success(String.format("₹%.2f deposited. New balance: ₹%.2f", amount, acc.getBalance()));
        } catch (IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    private static void withdraw(Account acc) {
        double amount = ConsoleUI.readDouble("Enter withdrawal amount (₹): ");
        try {
            bank.withdraw(acc, amount);
            ConsoleUI.success(String.format("₹%.2f withdrawn. New balance: ₹%.2f", amount, acc.getBalance()));
        } catch (IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    private static void transfer(Account acc) {
        String toAcc = ConsoleUI.readLine("Recipient Account Number: ");
        double amount = ConsoleUI.readDouble("Transfer Amount (₹)     : ");
        try {
            bank.transfer(acc, toAcc, amount);
            ConsoleUI.success(String.format("₹%.2f transferred to %s.", amount, toAcc));
        } catch (IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }

    private static void viewHistory(Account acc) {
        ConsoleUI.printLine();
        System.out.println("  TRANSACTION HISTORY — " + acc.getAccountNumber());
        ConsoleUI.printLine();
        var history = acc.getTransactionHistory();
        if (history.isEmpty()) {
            ConsoleUI.info("No transactions yet.");
        } else {
            history.forEach(t -> System.out.println("  " + t));
        }
        ConsoleUI.printLine();
    }

    private static void changePin(Account acc) {
        String oldPin = ConsoleUI.readLine("Current PIN : ");
        String newPin = ConsoleUI.readLine("New PIN     : ");
        String confirm = ConsoleUI.readLine("Confirm PIN : ");
        if (!newPin.equals(confirm)) { ConsoleUI.error("PINs do not match."); return; }
        try {
            bank.changePin(acc, oldPin, newPin);
            ConsoleUI.success("PIN changed successfully.");
        } catch (IllegalArgumentException e) {
            ConsoleUI.error(e.getMessage());
        }
    }
}
