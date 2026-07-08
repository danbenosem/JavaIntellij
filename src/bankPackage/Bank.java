package bankPackage;

import java.util.ArrayList;
import java.util.List;

public class Bank {
    private  String name;
    private ArrayList<Account> accounts;


    int count =0;
    public Bank(String name){
        this.name=name;

        accounts= new ArrayList<>();

    }

    public Account registerCustomer(String firstName, String lastName, String phoneNumber){

       Account account= new Account(++count,"1234",(firstName+" "+lastName),phoneNumber);
       accounts.add(account);


     return account;
    }

    public Account findAccount(int accountNumber) {
        for (Account account : accounts) {

            if (account.getAccountNumber() == accountNumber) {
                return account;
            }

        }
        throw new IllegalArgumentException("invalid account");
    }

    public int checkBalance(int accountNumber, String pin){
        Account account= findAccount(accountNumber);


        boolean isValid= account.validate_pin(pin);

        if (isValid) {
            return account.getBalance();
        }

        throw new IllegalArgumentException("invalid pin");




    }

    public void removeAccount(int accountNumber, String pin){

        Account account= findAccount(accountNumber);
        accounts.remove(account);


    }


    public int getNumberOfAccounts(){

        int numberOfAccounts=0;

        for (Account account : accounts){
               numberOfAccounts++;
        }
        return numberOfAccounts;
    }



        public void deposit(int accountNumber,int amount){

        Account account= findAccount(accountNumber);
        boolean isValidAmount= amount>0;

        if(isValidAmount) account.deposit(amount);

        else throw new IllegalArgumentException("invalid amount");
    }

    public void withdraw(int accountNumber, int amount, String pin) {

        Account account = findAccount(accountNumber);
        boolean invalidAmount= amount<=0;
        boolean invalidBalance=account.getBalance() < amount;
        boolean isValid= account.validate_pin(pin);

        if (invalidAmount) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if (invalidBalance) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        if (isValid) account.withdraw(amount,"1234");
        else   throw new IllegalArgumentException("invalid pin");
    }

    public void transfer(int senderAccountNumber, int receiverAccountNumber, int amount, String pin) {
        Account senderAccount = findAccount(senderAccountNumber);
        Account receiverAccount = findAccount(receiverAccountNumber);

        if (!senderAccount.validate_pin(pin)) {
            throw new IllegalArgumentException("Invalid PIN");
        }

        if (amount <= 0) {
            throw new IllegalArgumentException("Amount must be greater than 0");
        }

        if (senderAccount.getBalance() < amount) {
            throw new IllegalArgumentException("Insufficient balance");
        }

        senderAccount.withdraw(amount,"1234");
        receiverAccount.deposit(amount);
    }










}
