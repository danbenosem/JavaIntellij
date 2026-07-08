package bankPackage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.*;

public class BankTest {

    private Bank bank;

    @BeforeEach
 public void setUp(){
        String name = "Dan";
         bank = new Bank(name);

}



    @Test
    public void test_that_BankCanRegisterCustomer() {
        Account account = bank.registerCustomer("messi", "balondor", "08012345678");
        Account account2 = bank.registerCustomer("messi", "balondor", "08012345678");

        int numberOfAccounts= bank.getNumberOfAccounts();

        assertEquals(2,numberOfAccounts);

    }



    @Test
    public void test_that_registeredAccountCanBeFound() {
        Account account = bank.registerCustomer("bat", "man", "08012345678");

        int  accountNumber= account.getAccountNumber();
        Account retrivedAccount = bank.findAccount(accountNumber);

        assertEquals(account, retrivedAccount);
    }
    @Test
    public void findAccountMethod_ReturnsAnExceptionWhenAccountDoesNotExist() {
        assertThrows(IllegalArgumentException.class,()->bank.findAccount(100));
    }

    @Test
   public  void accountNumbersShouldBeUnique() {
        Account first = bank.registerCustomer("messi", "messi", "0822");
        Account second = bank.registerCustomer("messi", "messi", "0822");

        assertNotEquals(first.getAccountNumber(), second.getAccountNumber());
    }

    @Test
    public void test_to_check_balance(){
        Account first = bank.registerCustomer("main", "zoe", "08011111111");

        int balance =bank.checkBalance(1,"1234");
        assertEquals(0,balance);

    }

    @Test

    public void test_to_checkIf_removeAccountMethodWorks(){

        Account first_account = bank.registerCustomer("dan","ben","08070901023");
        Account second_account=   bank.registerCustomer("zongo","adamu","08070901023");

        int numberOfAccounts= bank.getNumberOfAccounts();

        assertEquals(2,numberOfAccounts);
        int accountNumber= first_account.getAccountNumber();

        bank.removeAccount(accountNumber,"1234");

        int numberOfAccounts_2= bank.getNumberOfAccounts();
        assertEquals(1,numberOfAccounts_2);

    }
     @Test
    public void depositOf200ResultsInBalanceOf200(){
        Account account=   bank.registerCustomer("zongo","adamu","08070901023");
        account.deposit(200);
        int balance= account.getBalance();
        assertEquals(200,balance);
    }

    @Test
    public void depositWithInvalidAmountThrowsException() {
        Account account = bank.registerCustomer("zongo", "adamu", "08070901023");

         assertThrows(IllegalArgumentException.class,()->bank.deposit(account.getAccountNumber(),-200));
    }



    @Test
    public void withdrawOf200FromBalance500LeavesBalance300() {
        Account account = bank.registerCustomer("ronaldo", "ebere", "08012345678");

        bank.deposit(account.getAccountNumber(), 500);

        bank.withdraw(account.getAccountNumber(), 200,"1234");

        assertEquals(300, bank.checkBalance(account.getAccountNumber(), "1234"));
    }

    @Test
    public void withdrawWithInvalidAmountThrowsException_withdrawMoreThanBalanceThrowsException() {
        Account account = bank.registerCustomer("John", "Doe", "08012345678");

      assertThrows(IllegalArgumentException.class,()->bank.withdraw(account.getAccountNumber(), -200 ,"1234"));

        bank.deposit(account.getAccountNumber(), 200);
      assertThrows(IllegalArgumentException.class,()->bank.withdraw(account.getAccountNumber(), 500,"1234"));
    }


    @Test
    public void transferMovesMoneyFromOneAccountToAnother() {
        Account sender = bank.registerCustomer("John", "Doe", "08011111111");
        Account receiver = bank.registerCustomer("Jane", "Doe", "08022222222");

        bank.deposit(sender.getAccountNumber(), 500);

        bank.transfer(sender.getAccountNumber(), receiver.getAccountNumber(), 200, "1234");

        assertEquals(300, bank.checkBalance(sender.getAccountNumber(), "1234"));
        assertEquals(200, bank.checkBalance(receiver.getAccountNumber(), "1234"));
    }





}













































