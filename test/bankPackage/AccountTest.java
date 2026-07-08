package bankPackage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class AccountTest {

    private Account account;


    @BeforeEach
    public void setUp(){

        String pin = "1234";
        int accountNumber=1;
        String name= "dan";
        String phoneNumber= "1234";
        account = new Account(accountNumber,  pin, name, phoneNumber);
    }

      @Test
     public void testThatDeposit200_balanceIs200(){


           account.deposit(200);
           assertEquals(200,account.getBalance());

      }
       @Test

    public void testThatDeposit_is_minus_50_balanceIsZero(){


        account.deposit(-50);
        assertEquals(0,account.getBalance());

    }

    @Test

    public void testThatWithdraw50_whenBalanceZero_balanceIsZero(){


        account.withdraw(50,"1234");
        assertEquals(0,account.getBalance());

    }

    @Test

    public void testThatWithdraw200_whenBalanceIs500_balanceIs300(){


        account.deposit(500);
        account.withdraw(200,"1234");

        assertEquals(300,account.getBalance());

    }



}
