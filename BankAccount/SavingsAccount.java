package BankAccount;

public class SavingsAccount extends BankAccount {
  private double interestRate;

  public SavingsAccount(String accountNumber, String accountHolderName, double balance, double interestRate) {
    super(accountNumber, accountHolderName, balance);
    this.interestRate = interestRate;
  }

  public void applyInterest() {
    double interest = balance * (interestRate / 100);
    balance += interest;
    System.out.println("Interest of ₱" + String.format("%.2f", interest) + " applied at " + interestRate + "% rate.");
  }
}
