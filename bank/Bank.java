package bank;
// import bank.Account;
import java.util.HashMap;
import java.util.Map;

public class Bank {
   private Map<String, Account> accounts = new HashMap<>();
   
   public void addAccount(Account account){
    accounts.put(account.getAccountNumber(), account);
   }
   public Account getAccount(String accountNumber){
       return accounts.get(accountNumber);
   }
   public void displayAllAccounts() {
       for (Account account : accounts.values()) {
           System.out.println("Account Number: " + account.getAccountNumber() +
                              ", Account Holder: " + account.getAccountHolderNAme() +
                              ", Balance: " + account.getAccountBalence());
       }
   }
}
