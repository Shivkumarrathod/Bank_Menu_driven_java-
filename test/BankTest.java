package test;

import bank.*;

public class BankTest {
    public static void main(String[] args) {
        Bank bank = new Bank();

        // Create accounts
        SavingsAccount acc1 = new SavingsAccount("101", "Alice", 5);
        CurrentAccount acc2 = new CurrentAccount("102", "Bob", 1000);

        // Add accounts to bank
        bank.addAccount(acc1);
        bank.addAccount(acc2);

        // Test deposit
        System.out.println("=== Testing Deposits ===");
        acc1.deposit(500);
        acc1.deposit(500);
        acc2.deposit(300);
        acc2.deposit(300);

        // Test withdraw
        System.out.println("\n=== Testing Withdrawals ===");
        acc1.withdraw(100);
        acc2.withdraw(200);

        // Test transfer
        System.out.println("\n=== Testing Transfers ===");
        acc1.transfer(acc2, 200);

        // Apply interest to savings account
        System.out.println("\n=== Applying Interest ===");
        acc1.applyInterest();

        // Display all accounts
        System.out.println("\n=== All Accounts ===");
        bank.displayAllAccounts();
    }
}
