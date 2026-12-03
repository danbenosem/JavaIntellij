package bankPackage;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

public class CentalBankTest {

    @Test


    public void testThatYouCanRegisterBank(){
        String centralBankName="CBN";
        CentralBank centralBank= new CentralBank(centralBankName);
        String  bankName = "dan";
        Bank bank = new Bank(bankName);
         centralBank.registerBank(bank);

         int numberOfBanks = centralBank.getSize();
         assertEquals(1,numberOfBanks);
    }


}
