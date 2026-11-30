package src;
import java.util.Scanner;

public class BankAccount {
  private double balance;

  // Constructor
  public BankAccount() {
    this.balance = 0.0;
  }

  // Deposit method
  public void deposit(double amount) {
    if (amount > 0) {
      balance += amount;
      System.out.println("Successfully deposited" + amount);
    } else {
      throw new IllegalArgumentException("Deposit amount must be positive.");
    }
  }

  // Get current balance
  public double getBalance() {
    return balance;
  }

  public static void main(String[] args) {
    BankAccount account = new BankAccount();
    Scanner scanner = new Scanner(System.in);

    System.out.println("Welcome to the Bank!");
    System.out.print("Enter amount to deposit:");

    double amount = scanner.nextDouble();
    try {
      account.deposit(amount);
      System.out.println("Current balance:" + account.getBalance());
    } catch (IllegalArgumentException e) {
      System.out.println("Error: " + e.getMessage());
    }

    scanner.close();
  }
}
