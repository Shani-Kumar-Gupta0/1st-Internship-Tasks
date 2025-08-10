package Task2;

import java.util.ArrayList;
import java.util.List;

public class User {
    final private String userId;
    final private String pin;
    private double balance;
    final private List<Transaction> transactions;

    public User(String userId, String pin, double balance) {
        this.userId = userId;
        this.pin = pin;
        this.balance = balance;
        this.transactions = new ArrayList<>();
    }

    public String getUserId() {
        return userId;
    }

    public boolean validatePin(String pin) {
        return this.pin.equals(pin);
    }

    public void addTransaction(String detail) {
        transactions.add(new Transaction(detail));
    }

    public void printTransactionHistory() {
        if (transactions.isEmpty()) {
            System.out.println("No transactions yet.");
            return;
        }

        System.out.println("Transaction History:");
        for (Transaction t : transactions) {
            System.out.println(t);
        }
    }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposited $" + amount);
    }

    public boolean withdraw(double amount) {
        if (balance >= amount) {
            balance -= amount;
            addTransaction("Withdrew $" + amount);
            return true;
        }
        return false;
    }
}

