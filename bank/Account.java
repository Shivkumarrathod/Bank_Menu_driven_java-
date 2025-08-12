package bank;

abstract public class Account {
    private String accountNumber;
    private double balance;
    private String accountHolderName;
    
    Account(String accountNumber, String accountHolderName) {
        this.accountNumber = accountNumber;
        this.accountHolderName = accountHolderName;
        this.balance = 0.0; // Initial balance is set to zero
    }

    //getters
    public String getAccountNumber(){
        return accountNumber;
    }
    public String getAccountHolderNAme(){
        return accountHolderName;
    }
    public double getAccountBalence(){
        return balance;
    }
    
    // Method to deposit money into the account
    public void deposit(double amount){
        if(amount>0){
            this.balance += amount;
            System.out.println("Deposited: " + amount + ", New Balance: " + balance);
        }
        else {
            System.out.println("Deposit amount must be positive.");
        }
    }
    public void withdraw(double amount){
        if(amount > 0 && amount <= balance){
            this.balance -= amount;
            System.out.println("Withdrew: " + amount + ", New Balance: " + balance);
        }
        else if(amount <= 0){
            System.out.println("Withdrawal amount must be positive.");
        }
        else {
            System.out.println("Insufficient balance for withdrawal.");
        }
    }
    public void transfer(Account target,double amount){
        if(amount > 0 && amount <= balance){
            this.balance -= amount;
            target.deposit(amount);
            System.out.println("Transferred: " + amount + " to " + target.getAccountHolderNAme() + ", New Balance: " + target.getAccountBalence());
        }
        else if(amount <= 0){
            System.out.println("Transfer amount must be positive.");
        }
        else {
            System.out.println("Insufficient balance for transfer.");
        }
    }

}
