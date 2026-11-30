package test;

import src.BankAccount;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.*;

public class BankAccountTest {
  private BankAccount account;

  @BeforeEach
  public void setUp() {
    account = new BankAccount();
  }

  // Test methods will be added here
  @Test 
  public void testInitialBalance() {
    assertEquals(0.0, account.getBalance());
  }

  @Test 
  public void testSingleDeposit() {
    account.deposit(10.0);
    assertEquals(10.0,account.getBalance());
  }

  @Test 
  public void testMultipleDeposit() {
    account.deposit(50.0);
    account.deposit(30.0);
    assertEquals(80.0, account.getBalance());
  }

  @Test 
  public void testNegativeDeposit() {
    assertThrows(IllegalArgumentException.class, () -> {
      account.deposit(-50);
    });
  }
}
