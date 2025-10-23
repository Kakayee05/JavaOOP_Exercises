package Bank;

import java.text.DecimalFormat;
import java.util.ArrayList;

class Account {
  private long accountNumber;
  private String customerName;
  private double balance;

  public Account(long accountNumber, String customerName, double balance) {
    this.accountNumber = accountNumber;
    this.customerName = customerName;
    this.balance = balance;
  }

  public long getAccountNumber() {
    return accountNumber;
  }

  public String getCustomerName() {
    return customerName;
  }

  public boolean deposit(double amount) {
    if (amount > 0) {
      balance += amount;
      return true;
    }
    return false;
  }

  public boolean withdraw(double amount) {
    if (amount > 0 && balance >= amount) {
      balance -= amount;
      return true;
    }
    return false;
  }

  public void printDetails() {
    System.out.println("Account No: " + accountNumber + " | Name: " + customerName + " | Balance: $" + balance);
  }
}

public class Bank {
  ArrayList<Account> accounts;

  public Bank() {
    this.accounts = new ArrayList<>();
  }

  private Account findAccount(long accountNumber) {
    for (Account account : this.accounts) {
      if (account.getAccountNumber() == accountNumber) {
        return account;
      }
    }
    return null;
  }

  public void addAccount(Account newAccount) {
    if (findAccount(newAccount.getAccountNumber()) == null) {
      this.accounts.add(newAccount);
      System.out.println(
          "[SUCCESS] Account " + newAccount.getAccountNumber() + " added for " + newAccount.getCustomerName() + ".");
    } else {
      System.out.println("[FAILURE] Account " + newAccount.getAccountNumber() + " already exists.");
    }
  }

  public void removeAccount(Account removeAccount) {
    accounts.remove(removeAccount);
    System.out.println("Successfully removed the account: " + removeAccount.getAccountNumber());
  }

  public void deposit(long accountNumber, double amount) {
    Account account = findAccount(accountNumber);
    if (account != null) {
      if (account.deposit(amount)) {
        System.out.println(
            "[SUCCESS] Deposited " + new DecimalFormat("$#,##0.00").format(amount) + " to Acct " + accountNumber);
      } else {
        System.out.println("[FAILURE] Deposit amount must be positive.");
      }
    } else {
      System.out.println("[FAILURE] Account " + accountNumber + " not found for deposit.");
    }
  }

  public void withdraw(long accountNumber, double amount) {
    Account account = findAccount(accountNumber);
    if (account != null) {
      if (account.withdraw(amount)) {
        System.out.println(
            "[SUCCESS] Withdrew " + new DecimalFormat("$#,##0.00").format(amount) + " from Acct " + accountNumber);
      } else {
        System.out
            .println("[FAILURE] Withdrawal failed. Insufficient funds or invalid amount for Acct " + accountNumber);
      }
    } else {
      System.out.println("[FAILURE] Account " + accountNumber + " not found for withdrawal.");
    }
  }

  public void printAllAccounts() {
    System.out.println("\n--- All Bank Accounts (" + accounts.size() + ") ---");
    if (accounts.isEmpty()) {
      System.out.println("No accounts currently registered.");
    } else {
      for (Account account : accounts) {
        account.printDetails();
      }
    }
    System.out.println("---------------------------------");
  }
}
