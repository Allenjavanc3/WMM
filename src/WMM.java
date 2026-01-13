import java.util.ArrayList;
import java.util.Scanner;

public class WMM {
    static ArrayList<User> users = new ArrayList<>();
    static Scanner sc = new Scanner(System.in);

    public static void main(String[] args) {
        while (true) {
            System.out.println("\n=== WMM - WHERE MONEY MEETS ===");
            System.out.println("1. Register");
            System.out.println("2. Login");
            System.out.println("3. Exit");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> register();
                case "2" -> login();
                case "3" -> {
                    System.out.println("Thank you for using WMM!");
                    System.exit(0);
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

    static void register() {
        System.out.print("Enter your name: ");
        String name = sc.nextLine();
        System.out.print("Enter your mobile number: ");
        String mobile = sc.nextLine();

        for (User u : users) {
            if (u.getMobileNumber().equals(mobile)) {
                System.out.println("This mobile number is already registered!");
                return;
            }
        }

        System.out.print("Set a 4-digit PIN: ");
        String pin = sc.nextLine();
        if (pin.length() != 4 || !pin.matches("\\d{4}")) {
            System.out.println("PIN must be 4 digits!");
            return;
        }

        users.add(new User(name, mobile, pin));
        System.out.println("Registration successful!");
    }

    static void login() {
        System.out.print("Enter your mobile number: ");
        String mobile = sc.nextLine();

        User currentUser = null;
        for (User u : users) {
            if (u.getMobileNumber().equals(mobile)) {
                currentUser = u;
                break;
            }
        }

        if (currentUser == null) {
            System.out.println("Error: This mobile number is not registered!");
            return;
        }

        System.out.print("Enter your 4-digit PIN: ");
        String pinInput = sc.nextLine();
        if (!currentUser.verifyPin(pinInput)) {
            System.out.println("Error: Incorrect PIN!");
            return;
        }

        System.out.println("Welcome " + currentUser.getName() + "!");
        currentUser.displayBalance();

        while (true) {
            System.out.println("\n--- Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Send Money");
            System.out.println("4. Transaction History");
            System.out.println("5. Logout");
            System.out.print("Choose an option: ");
            String choice = sc.nextLine();

            switch (choice) {
                case "1" -> deposit(currentUser);
                case "2" -> withdraw(currentUser);
                case "3" -> sendMoney(currentUser);
                case "4" -> currentUser.displayTransactions();
                case "5" -> {
                    System.out.println("Logged out.");
                    return;
                }
                default -> System.out.println("Invalid choice, try again.");
            }
        }
    }

    static void deposit(User user) {
        System.out.print("Enter amount to deposit: ");
        try {
            double amount = Double.parseDouble(sc.nextLine());
            if (amount <= 0) {
                System.out.println("Amount must be positive!");
                return;
            }
            user.deposit(amount);
            System.out.println("Deposit successful!");
            user.displayBalance();
        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
        }
    }

    static void withdraw(User user) {
        System.out.print("Enter amount to withdraw: ");
        try {
            double amount = Double.parseDouble(sc.nextLine());
            if (amount <= 0) {
                System.out.println("Amount must be positive!");
                return;
            }

            if (user.withdraw(amount)) {
                System.out.println("Withdrawal successful!");
                user.displayBalance();
            } else {
                System.out.println("Insufficient balance!");
            }

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
        }
    }

    static void sendMoney(User sender) {
        System.out.print("Enter recipient mobile number: ");
        String recipientMobile = sc.nextLine();

        User recipient = null;
        for (User u : users) {
            if (u.getMobileNumber().equals(recipientMobile)) {
                recipient = u;
                break;
            }
        }

        if (recipient == null) {
            System.out.println("Error: Recipient not found!");
            return;
        }

        System.out.print("Enter amount to send: ");
        try {
            double amount = Double.parseDouble(sc.nextLine());
            if (amount <= 0) {
                System.out.println("Amount must be positive!");
                return;
            }
            if (!sender.withdraw(amount)) {
                System.out.println("Insufficient balance!");
                return;
            }

            recipient.deposit(amount);
            sender.addTransaction("Sent " + String.format("%.2f", amount) + " to " + recipient.getName());
            recipient.addTransaction("Received " + String.format("%.2f", amount) + " from " + sender.getName());

            System.out.println("Transaction successful!");
            sender.displayBalance();

        } catch (NumberFormatException e) {
            System.out.println("Invalid amount!");
        }
    }
}
