package bank;
import bank.Account;

public class SavingsAccount extends Account {
    private double interestRate;

    public SavingsAccount(String accountNumber, String accountHolderName, double interestRate) {
        super(accountNumber, accountHolderName);
        this.interestRate = interestRate;
    }

    public void applyInterest() {
        double interest = getAccountBalence() * interestRate / 100;
        deposit(interest);
        System.out.println("Interest applied: " + interest);
    }
}
