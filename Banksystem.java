import java.io.*;
import java.util.Scanner;

// Class representing a single bank account
class BankAccount {
    private String owner;
    private double balance;

    BankAccount(String owner, double initialBalance) {
        this.owner = owner;
        this.balance = initialBalance;
    }

    // Deposit money
    void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("✅ Deposited: ₹" + amount);
        } else {
            System.out.println("❌ Invalid amount!");
        }
    }

    // Withdraw money
    void withdraw(double amount) {
        if (amount <= 0) {
            System.out.println("❌ Invalid amount!");
        } else if (amount <= balance) {
            balance -= amount;
            System.out.println("✅ Withdrawn: ₹" + amount);
        } else {
            System.out.println("⚠️ Insufficient funds!");
        }
    }

    // Check current balance
    void checkBalance() {
        System.out.println("💰 " + owner + "'s Current Balance: ₹" + balance);
    }

    // Save account details to file
    void saveToFile() {
        try (FileWriter fw = new FileWriter("account_data.txt")) {
            fw.write("Account Holder: " + owner + "\n");
            fw.write("Balance: ₹" + balance + "\n");
            System.out.println("📁 Account data saved successfully!");
        } catch (IOException e) {
            System.out.println("⚠️ Error saving data: " + e.getMessage());
        }
    }

    // Load balance from file if available
    static double loadBalance(String owner) {
        File file = new File("account_data.txt");
        if (!file.exists()) return 1000; // Default starting balance

        try (BufferedReader br = new BufferedReader(new FileReader(file))) {
            String line;
            while ((line = br.readLine()) != null) {
                if (line.startsWith("Balance:")) {
                    String balanceStr = line.replace("Balance: ₹", "").trim();
                    return Double.parseDouble(balanceStr);
                }
            }
        } catch (Exception e) {
            System.out.println("⚠️ Could not load previous balance.");
        }
        return 1000;
    }
}

// Main program class
public class Banksystem {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.println("🏦 Welcome to Simple Bank Account System");
        System.out.print("Enter account holder name: ");
        String name = sc.nextLine();

        // Load balance if available
        double initialBalance = BankAccount.loadBalance(name);
        BankAccount account = new BankAccount(name, initialBalance);

        while (true) {
            System.out.println("\n=== MENU ===");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Check Balance");
            System.out.println("4. Save & Exit");
            System.out.print("Enter choice: ");
            int choice = sc.nextInt();

            switch (choice) {
                case 1 -> {
                    System.out.print("Enter deposit amount: ₹");
                    double amount = sc.nextDouble();
                    account.deposit(amount);
                }
                case 2 -> {
                    System.out.print("Enter withdrawal amount: ₹");
                    double amount = sc.nextDouble();
                    account.withdraw(amount);
                }
                case 3 -> account.checkBalance();
                case 4 -> {
                    account.saveToFile();
                    System.out.println("👋 Thank you for using our bank system!");
                    return;
                }
                default -> System.out.println("❌ Invalid choice! Try again.");
            }
        }
    }
}
