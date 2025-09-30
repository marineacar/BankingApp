package banking;

import java.util.Scanner;
import banking.exception.NotEnoughMoneyException;
import banking.model.Account;

public class App {
  public static void main(String[] args) {
    System.out.println("Banking App running ...");
    //Initialization
    Scanner input = new Scanner(System.in);
    Account account = new Account();
    account.depositMoney(1000.0);
    //Input
    System.out.print("How much money do you want to withdraw? ");
    double amount = input.nextDouble();
    //Processing
    try {
      account.withdrawMoney(amount);
    } catch(NotEnoughMoneyException e) {
      System.out.println(e.getMessage());
    }
    //Output
    System.out.println(account);
  }
}
