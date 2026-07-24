class Bank{
    private String name;
    private int balance;
    Bank(String name, int balance){
        this.name=name;
        this.balance=balance;
    }
    //getter methods->only return the values
    public String getName(){
        return name;
    }
    public int getBalance(){
        return balance;
    }//setter methods-> Change the values
    public void deposit(int amount){
        balance+=amount;
    }
    public void withdraw(int amount){
        if(amount>balance){
            System.out.println("Insufficient balance");
        }
        else{
            balance-=amount;
        }
    }
}

public class Encaplsulation{
    public static void main(String [] args){
        Bank bank = new Bank("John", 1000);
        bank.deposit(2000);
        bank.withdraw(250);
        System.out.println(bank.getName());
        System.out.println(bank.getBalance());
    }
}