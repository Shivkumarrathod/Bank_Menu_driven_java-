package bank;
import bank.Account;

public class CurrentAccount extends Account {
    private double overdraftLimit;


    public CurrentAccount(String accountNumber, String accountHolderName, double overdraftLimit) {
        super(accountNumber, accountHolderName);
        this.overdraftLimit = overdraftLimit;
    }

    @Override
    public void withdraw(double amount) {
        if(amount > 0 && (getAccountBalence() + overdraftLimit) >= amount){
            double newBalance = getAccountBalence() - amount;
            try {
                java.lang.reflect.Field balanceField = Account.class.getDeclaredField("balance");
                balanceField.setAccessible(true);
                balanceField.set(this, newBalance);
            } catch (Exception e) {
                e.printStackTrace();
            }
            System.out.println("Withdrew: " + amount + ", New Balance: " + newBalance);
        } else {
            System.out.println("Invalid withdraw amount or overdraft limit exceeded.");
        }
    }
}
