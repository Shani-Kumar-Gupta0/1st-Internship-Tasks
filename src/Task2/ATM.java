package Task2;

import java.util.Scanner;

public class ATM {
    final private BankDatabase bank;
    final private Scanner scanner;

    public ATM(BankDatabase bank) {
        this.bank = bank;
        this.scanner = new Scanner(System.in);
    }

    public void start() {
        System.out.println();
        System.out.println("*************************** Welcome to the Java ATM! ***************************");

        User currentUser = null;
        while (currentUser == null) {
            System.out.print("Enter User ID: ");
            String userId = scanner.nextLine();
            System.out.print("Enter PIN: ");
            String pin = scanner.nextLine();

            currentUser = bank.authenticateUser(userId, pin);

            if (currentUser == null) {
                System.out.println("Invalid credentials. Please try again.\n");
            }
        }

        System.out.println("Login successful. Welcome, " + currentUser.getUserId() + "!\n");

        int choice;
        do {
            System.out.println("1. Transactions History");
            System.out.println("2. Withdraw");
            System.out.println("3. Deposit");
            System.out.println("4. Transfer");
            System.out.println("5. Quit");
            System.out.print("Choose an option: ");
            choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    currentUser.printTransactionHistory();
                    break;
                case 2:
                    performWithdraw(currentUser);
                    break;
                case 3:
                    performDeposit(currentUser);
                    break;
                case 4:
                    performTransfer(currentUser);
                    break;
                case 5:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    break;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
            System.out.println();
        } while (choice != 5);
    }

    private void performWithdraw(User user) {
        System.out.print("Enter amount to withdraw: ");
        double amount = scanner.nextDouble();
        if (user.withdraw(amount)) {
            System.out.println("Withdrawal successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }

    private void performDeposit(User user) {
        System.out.print("Enter amount to deposit: ");
        double amount = scanner.nextDouble();
        user.deposit(amount);
        System.out.println("Deposit successful.");
    }

    private void performTransfer(User user) {
        scanner.nextLine();
        System.out.print("Enter recipient User ID: ");
        String recipientId = scanner.nextLine();
        User recipient = bank.getUser(recipientId);

        if (recipient == null) {
            System.out.println("User not found.");
            return;
        }

        System.out.print("Enter amount to transfer: ");
        double amount = scanner.nextDouble();

        if (user.withdraw(amount)) {
            recipient.deposit(amount);
            user.addTransaction("Transferred $" + amount + " to " + recipientId);
            recipient.addTransaction("Received $" + amount + " from " + user.getUserId());
            System.out.println("Transfer successful.");
        } else {
            System.out.println("Insufficient balance.");
        }
    }
}
