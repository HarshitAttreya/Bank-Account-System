package com.bank.service;

import com.bank.model.Account;

import java.io.*;
import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;
import java.util.*;

public class BankService {

    private Map<String, Account> accounts = new HashMap<>();
    private static final String DATA_FILE = "accounts.dat";
    private static final DateTimeFormatter FMT =
        DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

    public BankService() {
        loadAccounts();
    }

    // ─── Create Account ────────────────────────────────────────────────────────
    public Account createAccount(String name, String pin,
                                  double initialDeposit, String type) {
        if (initialDeposit < 500) {
            throw new IllegalArgumentException("Minimum initial deposit is ₹500.");
        }
        String accNo = generateAccountNumber();
        Account acc = new Account(accNo, name, pin, initialDeposit, type);
        accounts.put(accNo, acc);
        saveAccounts();
        return acc;
    }

    // ─── Login ─────────────────────────────────────────────────────────────────
    public Account login(String accountNumber, String pin) {
        Account acc = accounts.get(accountNumber);
        if (acc == null) throw new IllegalArgumentException("Account not found.");
        if (!acc.getPin().equals(pin)) throw new IllegalArgumentException("Incorrect PIN.");
        return acc;
    }

    // ─── Deposit ───────────────────────────────────────────────────────────────
    public void deposit(Account acc, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        acc.setBalance(acc.getBalance() + amount);
        acc.addTransaction(now() + " | CREDIT  | ₹" + String.format("%.2f", amount)
            + " | Balance: ₹" + String.format("%.2f", acc.getBalance()));
        saveAccounts();
    }

    // ─── Withdraw ──────────────────────────────────────────────────────────────
    public void withdraw(Account acc, double amount) {
        if (amount <= 0) throw new IllegalArgumentException("Amount must be positive.");
        if (amount > acc.getBalance()) throw new IllegalArgumentException("Insufficient balance.");
        if (acc.getBalance() - amount < 500)
            throw new IllegalArgumentException("Cannot go below minimum balance of ₹500.");
        acc.setBalance(acc.getBalance() - amount);
        acc.addTransaction(now() + " | DEBIT   | ₹" + String.format("%.2f", amount)
            + " | Balance: ₹" + String.format("%.2f", acc.getBalance()));
        saveAccounts();
    }

    // ─── Transfer ──────────────────────────────────────────────────────────────
    public void transfer(Account from, String toAccountNo, double amount) {
        Account to = accounts.get(toAccountNo);
        if (to == null) throw new IllegalArgumentException("Recipient account not found.");
        if (from.getAccountNumber().equals(toAccountNo))
            throw new IllegalArgumentException("Cannot transfer to the same account.");
        withdraw(from, amount);
        deposit(to, amount);
        from.addTransaction(now() + " | TRANSFER OUT | To: " + toAccountNo
            + " | ₹" + String.format("%.2f", amount));
        to.addTransaction(now() + " | TRANSFER IN  | From: " + from.getAccountNumber()
            + " | ₹" + String.format("%.2f", amount));
        saveAccounts();
    }

    // ─── Change PIN ────────────────────────────────────────────────────────────
    public void changePin(Account acc, String oldPin, String newPin) {
        if (!acc.getPin().equals(oldPin)) throw new IllegalArgumentException("Old PIN is incorrect.");
        if (newPin.length() != 4 || !newPin.matches("\\d+"))
            throw new IllegalArgumentException("PIN must be exactly 4 digits.");
        acc.setPin(newPin);
        saveAccounts();
    }

    // ─── Helpers ───────────────────────────────────────────────────────────────
    private String generateAccountNumber() {
        String num;
        do {
            num = "ACC" + (100000 + new Random().nextInt(900000));
        } while (accounts.containsKey(num));
        return num;
    }

    private String now() {
        return LocalDateTime.now().format(FMT);
    }

    // ─── Persistence ───────────────────────────────────────────────────────────
    @SuppressWarnings("unchecked")
    private void loadAccounts() {
        File f = new File(DATA_FILE);
        if (!f.exists()) return;
        try (ObjectInputStream ois = new ObjectInputStream(new FileInputStream(f))) {
            accounts = (Map<String, Account>) ois.readObject();
        } catch (Exception e) {
            System.out.println("Note: Could not load saved data. Starting fresh.");
        }
    }

    private void saveAccounts() {
        try (ObjectOutputStream oos = new ObjectOutputStream(new FileOutputStream(DATA_FILE))) {
            oos.writeObject(accounts);
        } catch (IOException e) {
            System.out.println("Warning: Could not save data: " + e.getMessage());
        }
    }
}
