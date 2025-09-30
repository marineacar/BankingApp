package banking.model;

import banking.exception.NotEnoughMoneyException;

public class Account {
  private double balance;

  public void depositMoney(double amount) {
    balance+=round(amount);
  }

  public void withdrawMoney(double amount) throws NotEnoughMoneyException {
    amount = round(amount);
    if (balance-amount>=0) {
      balance-=amount;
    } else {
        throw new NotEnoughMoneyException("Not enough money!");
    }
  }

  public double getBalance() {
    return balance;
  }

  public String toString() {
    return Double.toString(balance);
  }

  private double round(double amount) {
    return (double)Math.round(amount * 100)/100;
  }
}
