/*
Problem Statement:
Implement a Simple Banking System in Java that allows users to:
- Create new accounts with account number, holder's name, and initial deposit.
- Deposit money to an existing account.
- Withdraw money from an account with balance checks.
- Check the balance and account details.
The system should handle invalid operations gracefully such as duplicate account creation,
account not found, and insufficient balance on withdrawal.
This code is written independently without AI assistance.
*/


import java.util.HashMap;
import java.util.Map;
import java.util.Scanner;

class Account {
    private String accountNumber;
    private String holderName;
    private double balance;

    public Account(String accountNumber, String holderName, double balance) {
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public String getHolderName() {
        return holderName;
    }

    public double getBalance() {
        return balance;
    }

    public void deposit(double amount) {
        if (amount > 0) balance += amount;
    }

    public boolean withdraw(double amount) {
        if (amount > 0 && balance >= amount) {
            balance -= amount;
            return true;
        }
        return false;
    }
}

public class BankingSystem {
    static Map<String, Account> accounts = new HashMap<>();
    static Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        System.out.println("---- Welcome to Simple Banking System ----");
        while (true) {
            System.out.println("\n1. Create Account\n2. Deposit\n3. Withdraw\n4. Check Balance\n5. Exit");
            System.out.print("Choose option: ");
            int choice = scanner.nextInt();
            scanner.nextLine(); // consume newline

            switch (choice) {
                case 1:
                    createAccount();
                    break;
                case 2:
                    deposit();
                    break;
                case 3:
                    withdraw();
                    break;
                case 4:
                    checkBalance();
                    break;
                case 5:
                    System.out.println("Thank you for using our banking system!");
                    return;
                default:
                    System.out.println("Invalid choice. Try again.");
            }
        }
    }

    static void createAccount() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        if (accounts.containsKey(accNo)) {
            System.out.println("Account with this number already exists.");
            return;
        }
        System.out.print("Enter account holder's name: ");
        String name = scanner.nextLine();
        System.out.print("Enter initial deposit: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        accounts.put(accNo, new Account(accNo, name, amount));
        System.out.println("Account created successfully!");
    }

    static void deposit() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.print("Enter deposit amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        acc.deposit(amount);
        System.out.println("Deposit successful. Current balance: " + acc.getBalance());
    }

    static void withdraw() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.print("Enter withdrawal amount: ");
        double amount = scanner.nextDouble();
        scanner.nextLine(); // consume newline
        if (acc.withdraw(amount)) {
            System.out.println("Withdrawal successful. Current balance: " + acc.getBalance());
        } else {
            System.out.println("Insufficient balance or invalid amount.");
        }
    }

    static void checkBalance() {
        System.out.print("Enter account number: ");
        String accNo = scanner.nextLine();
        Account acc = accounts.get(accNo);
        if (acc == null) {
            System.out.println("Account not found.");
            return;
        }
        System.out.println("Account Holder: " + acc.getHolderName());
        System.out.println("Current Balance: " + acc.getBalance());
    }
}
