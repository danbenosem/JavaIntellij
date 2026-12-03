package bankPackage;

import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;
import static org.junit.jupiter.api.Assertions.assertThrows;
import static org.junit.jupiter.api.Assertions.assertTrue;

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

    public void testThatNegativeDepositThrowsExceptionAndBalanceStaysZero(){
        assertThrows(IllegalArgumentException.class, () -> account.deposit(-50));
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

    @Test
    public void testPinUsesTextInsteadOfStringObjectIdentity(){
        assertTrue(account.validate_pin(new String("1234")));
    }

    @Test
    public void testNegativeWithdrawalThrowsException(){
        account.deposit(100);

        assertThrows(IllegalArgumentException.class, () -> account.withdraw(-50, "1234"));
        assertEquals(100, account.getBalance());
    }



}
