package com.bank.model;

import java.io.Serializable;
import java.util.ArrayList;
import java.util.List;

public class Account implements Serializable {
    private static final long serialVersionUID = 1L;
    private String accountNumber;
    private String accountHolderName;
    private String pin;
    private double balance;
    private String accountType; // SAVINGS or CURRENT
    private List<String> transactionHistory;

    public Account(String accountNumber, String accountHolderName, String pin,
                   double initialDeposit, String accountType) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.pin = pin;
        this.balance = initialDeposit;
        this.accountType = accountType;
        this.transactionHistory = new ArrayList<>();
        transactionHistory.add("Account opened | Initial deposit: ₹" + initialDeposit);
    }

    // Getters
    public String getAccountNumber()     { return accountNumber; }
    public String getAccountHolderName() { return accountHolderName; }
    public String getPin()               { return pin; }
    public double getBalance()           { return balance; }
    public String getAccountType()       { return accountType; }
    public List<String> getTransactionHistory() { return transactionHistory; }

    // Setters
    public void setBalance(double balance)   { this.balance = balance; }
    public void setPin(String pin)           { this.pin = pin; }

    public void addTransaction(String record) {
        transactionHistory.add(record);
    }

    @Override
    public String toString() {
        return String.format(
            "Account No : %s\nHolder     : %s\nType       : %s\nBalance    : ₹%.2f",
            accountNumber, accountHolderName, accountType, balance
        );
    }
}
