package BankAccount;

public class BankAccountMain {
  public static void main(String[] args) {
    SavingsAccount acc = new SavingsAccount("123456789", "Kyle Alba", 10000.0, 5.0);

    acc.displayInfo();
    acc.deposit(2000);
    acc.withdraw(1500);
    acc.checkBalance();

    acc.applyInterest();
    acc.checkBalance();
  }
}
