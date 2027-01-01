public class Main {
    public static void main(String[] args) {

        BankAccount account = new BankAccount("Akshaya", 24);

        account.deposit(4000);
        account.withdraw(2000);

        account.displayDetails();
    }
}