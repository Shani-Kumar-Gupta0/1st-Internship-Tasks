package Task2;

public class ATMSystem {
    public static void main(String[] args) {
        BankDatabase bank = new BankDatabase();
        ATM atm = new ATM(bank);
        atm.start();
    }
}
