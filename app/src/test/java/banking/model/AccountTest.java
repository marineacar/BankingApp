package banking.model;

import banking.exception.NotEnoughMoneyException;

import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.BeforeEach;
import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.fail;

public class AccountTest {

Account account;

@BeforeEach//Startmethode für jeden einzelnen Test
void setup(){
account = new Account();
account.depositMoney(1000);
}

@Test
void testDepositMonney(){
    //Code, der den Zustand vor Aufruf der Methode sichert oder herstellt
    double balanceBefore = account.getBalance();
    account.depositMoney(200);
    // Code, der überprüft, ob der erwartete Wert den tatsächlichen Wert entspricht
    assertEquals(balanceBefore + 200, account.getBalance());
}

@Test
void testWithDrawMonaySuccess()throws NotEnoughMoneyException{
double amount = 200;
double balance = account.getBalance();
account.withdrawMoney(amount);
double amountAfter = account.getBalance();
assertEquals(balance-amount, amountAfter);
}

@Test
void testWithDrawMonayException() {
double balance= account.getBalance();
try{
account.withdrawMoney(balance+1);
fail("Account overdrawn!");
}catch(NotEnoughMoneyException e){

}

}
}
