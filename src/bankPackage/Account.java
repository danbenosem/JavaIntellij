package bankPackage;

public class Account {
    private int balance =0;
    private final String pin;
    private int accountNumber;
    private String name;
    private  String phoneNumber;

    public Account(int accountNumber, String pin,String name, String phoneNumber){

        this.pin= pin;
        this.accountNumber=accountNumber;
        this.name= name;
        this.phoneNumber=phoneNumber;

    }

    public void deposit (int amount){
        if(amount>0) balance = balance + amount ;
        else throw new IllegalArgumentException("invalid amount");


    }

    public void withdraw (int amount,String pin){
        if (amount < 0) {
            throw new IllegalArgumentException("invalid amount");
        }

        boolean isValidate = validate_pin(pin);
        if (isValidate && balance>=amount) balance = balance - amount ;



    }

    public boolean validate_pin(String userInput){
        return pin.equals(userInput);

    }



    public int getBalance(){
        return balance;

    }

    public int getAccountNumber() {
        return accountNumber;
    }
}
