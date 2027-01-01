public class BankAccount {
    private String accountHolder;
    private double balance;
    public BankAccount(String name,double amount){
        accountHolder=name;
        if(amount>=0){
            balance=amount;
        }else{
            balance=0;
        }
    }
    public double getBalance(){
        return balance;
    }
    public void deposit(double amount){
        if (amount>0){
            balance=balance+amount;
        }else{
            System.out.print("Invalid amount");
        }
    }
    public void withdraw(double amount){
        if(amount>0 && amount<=balance){
            balance=balance-amount;
        }else{
            System.out.print("Withdrawal unsuccessful");
        }
    }
    public void displayDetails(){
        System.out.print("Account Holder :"+accountHolder);
        System.out.print("Balance:"+balance);
    }
}
