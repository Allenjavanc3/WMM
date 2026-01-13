import java.util.ArrayList;

public class User {
    private String name;
    private String mobileNumber;
    private String pin;  // NEW
    private double balance;
    private ArrayList<String> transactionHistory;

    public User(String name, String mobileNumber, String pin) {
        this.name = name;
        this.mobileNumber = mobileNumber;
        this.pin = pin;
        this.balance = 0.0;
        this.transactionHistory = new ArrayList<>();
    }

    public String getName() { return name; }
    public String getMobileNumber() { return mobileNumber; }
    public boolean verifyPin(String inputPin) { return this.pin.equals(inputPin); }  // NEW
    public double getBalance() { return balance; }

    public void deposit(double amount) {
        balance += amount;
        addTransaction("Deposited: " + String.format("%.2f", amount));
    }

    public boolean withdraw(double amount) {
        if (amount > balance) return false;
        balance -= amount;
        addTransaction("Withdrew: " + String.format("%.2f", amount));
        return true;
    }

    public void addTransaction(String transaction) {
        transactionHistory.add(transaction);
    }

    public void displayBalance() {
        System.out.printf("Current Balance: %.2f%n", balance);
    }

    public void displayTransactions() {
        System.out.println("Transaction History:");
        if (transactionHistory.isEmpty()) System.out.println("No transactions yet.");
        else for (String t : transactionHistory) System.out.println(t);
    }
}
