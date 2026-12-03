package bankPackage;

import java.util.ArrayList;

public class CentralBank {


    private String name;

    private ArrayList<Bank> banks;

    int license=0;
    public CentralBank(String name){
        this.name= name;
        this.banks= new ArrayList<>();

    }

    public void registerBank(Bank bank){
        banks.add(bank);


    }

    public int  getSize(){
        return banks.size();

    }



}
