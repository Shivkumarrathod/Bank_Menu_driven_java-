package bank;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Bank bank = new Bank();
        Scanner sc = new Scanner(System.in);

        // Sample accounts
        bank.addAccount(new SavingsAccount("101", "Alice", 5));
        bank.addAccount(new CurrentAccount("102", "Bob", 1000));

        while (true) {
            System.out.println("\n=== Banking Menu ===");
            System.out.println("1. Create Savings Account");
            System.out.println("2. Create Current Account");
            System.out.println("3. Deposit");
            System.out.println("4. Withdraw");
            System.out.println("5. Transfer");
            System.out.println("6. Check Balance");
            System.out.println("7. Display All Accounts");
            System.out.println("0. Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 0) break;

            switch (choice) {
                case 1: // Create Savings Account
                    System.out.print("Enter account number: ");
                    String sAccNum = sc.next();
                    System.out.print("Enter account holder name: ");
                    String sName = sc.next();
                    System.out.print("Enter interest rate (%): ");
                    double rate = sc.nextDouble();
                    bank.addAccount(new SavingsAccount(sAccNum, sName, rate));
                    System.out.println("Savings account created successfully.");
                    break;

                case 2: // Create Current Account
                    System.out.print("Enter account number: ");
                    String cAccNum = sc.next();
                    System.out.print("Enter account holder name: ");
                    String cName = sc.next();
                    System.out.print("Enter overdraft limit: ");
                    double limit = sc.nextDouble();
                    bank.addAccount(new CurrentAccount(cAccNum, cName, limit));
                    System.out.println("Current account created successfully.");
                    break;

                case 3: // Deposit
                    Account depAccount = getAccountFromUser(bank, sc);
                    if (depAccount != null) {
                        System.out.print("Enter deposit amount: ");
                        double depAmt = sc.nextDouble();
                        depAccount.deposit(depAmt);
                    }
                    break;

                case 4: // Withdraw
                    Account wAccount = getAccountFromUser(bank, sc);
                    if (wAccount != null) {
                        System.out.print("Enter withdraw amount: ");
                        double wAmt = sc.nextDouble();
                        wAccount.withdraw(wAmt);
                    }
                    break;

                case 5: // Transfer
                    System.out.print("Enter your account number: ");
                    String fromAccNum = sc.next();
                    Account fromAcc = bank.getAccount(fromAccNum);
                    if (fromAcc == null) {
                        System.out.println("Source account not found!");
                        break;
                    }
                    System.out.print("Enter target account number: ");
                    String toAccNum = sc.next();
                    Account toAcc = bank.getAccount(toAccNum);
                    if (toAcc == null) {
                        System.out.println("Target account not found!");
                        break;
                    }
                    System.out.print("Enter transfer amount: ");
                    double tAmt = sc.nextDouble();
                    fromAcc.transfer(toAcc, tAmt);
                    break;

                case 6: // Check Balance
                    Account balAccount = getAccountFromUser(bank, sc);
                    if (balAccount != null) {
                        System.out.println("Balance: " + balAccount.getAccountBalence());
                    }
                    break;

                case 7: // Display All
                    bank.displayAllAccounts();
                    break;

                default:
                    System.out.println("Invalid choice.");
            }
        }
        sc.close();
    }

    // Helper method to avoid repeating code
    private static Account getAccountFromUser(Bank bank, Scanner sc) {
        System.out.print("Enter account number: ");
        String accNum = sc.next();
        Account account = bank.getAccount(accNum);
        if (account == null) {
            System.out.println("Account not found!");
            return null;
        }
        return account;
    }
}
