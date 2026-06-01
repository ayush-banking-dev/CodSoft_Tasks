import java.util.Scanner;

// User ke Bank Account ko represent karne ke liye class
class BankAccount {
    private double balance;

    public BankAccount(double initialBalance) {
        this.balance = initialBalance;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) {
            balance += amount;
            System.out.println("Successfully deposited: ₹" + amount);
        } else {
            System.out.println("Invalid deposit amount.");
        }
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && amount <= balance) {
            balance -= amount;
            System.out.println("Successfully withdrawn: ₹" + amount);
            return true;
        } else if (amount > balance) {
            System.out.println("Error: Insufficient balance!");
            return false;
        } else {
            System.out.println("Invalid withdrawal amount.");
            return false;
        }
    }
}

// ATM Machine ko represent karne ke liye class
class ATM {
    private BankAccount account;

    public ATM(BankAccount account) {
        this.account = account;
    }

    public void start() {
        Scanner scanner = new Scanner(System.in);
        boolean exit = false;

        while (!exit) {
            System.out.println("\n--- ATM Menu ---");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Money");
            System.out.println("3. Withdraw Money");
            System.out.println("4. Exit");
            System.out.print("Choose an option: ");

            int choice = scanner.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Current Balance: ₹" + account.getBalance());
                    break;
                case 2:
                    System.out.print("Enter deposit amount: ₹");
                    double depAmount = scanner.nextDouble();
                    account.deposit(depAmount);
                    break;
                case 3:
                    System.out.print("Enter withdrawal amount: ₹");
                    double withAmount = scanner.nextDouble();
                    account.withdraw(withAmount);
                    break;
                case 4:
                    System.out.println("Thank you for using the ATM. Goodbye!");
                    exit = true;
                    break;
                default:
                    System.out.println("Invalid choice. Please try again.");
            }
        }
        scanner.close();
    }
}

// Main Class jisse program chalega
public class ATMInterface {
    public static void main(String[] args) {
        // Shuruat mein account mein ₹5000 ka balance rakh rahe hain
        BankAccount userAccount = new BankAccount(5000.0);
        ATM atm = new ATM(userAccount);
        atm.start();
    }
}
