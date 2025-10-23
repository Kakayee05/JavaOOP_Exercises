package Bank;
public class BankMain {
  public static void main(String[] args) {
    // 1. Setup the Bank
        Bank myBank = new Bank();
        System.out.println("Bank System Initialized.");

        // 2. Create and Add Accounts
        System.out.println("\n*** Adding Accounts ***");
        Account acc1 = new Account(1001, "Elara Vance", 500.00);
        Account acc2 = new Account(2002, "Kaelen Rix", 1250.75);
        
        myBank.addAccount(acc1);
        myBank.addAccount(acc2);
        myBank.printAllAccounts();

        System.out.println("\n*** Performing Transactions ***");
        
        myBank.deposit(1001, 300.00);
        
        myBank.withdraw(2002, 50.50);
        
        myBank.withdraw(1001, 1000.00);
        
        myBank.printAllAccounts(); 

        System.out.println("\n*** Removing an Account ***");
        myBank.removeAccount(acc2);
        
        myBank.printAllAccounts();
  }
}
