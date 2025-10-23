package BankAccount;

public class BankAccount {
  private String accountNumber;
  private String accountHolderName;
  protected double balance;

  public BankAccount(String accountNumber, String accountHolderName, double balance) {
    this.accountNumber = accountNumber;
    this.accountHolderName = accountHolderName;
    this.balance = balance;
  }

  public void deposit(double amount) {
    if (amount > 0) {
      balance += amount;
      System.out.println("Deposited: ₱" + amount);
    } else {
      System.out.println("Deposit amount must be positive.");
    }
  }

  public void withdraw(double amount) {
    if (amount > 0 && amount <= balance) {
      balance -= amount;
      System.out.println("Withdrawn: ₱" + amount);
    } else {
      System.out.println("Invalid withdraw amount or insufficient balance.");
    }
  }

  public void checkBalance() {
    System.out.println("Current Balance: ₱" + balance);
  }

  public void displayInfo() {
    System.out.println("\n--- Account Information ---");
    System.out.println("Account Number: " + accountNumber);
    System.out.println("Account Holder: " + accountHolderName);
    System.out.println("Balance: ₱" + balance);
  }
}
