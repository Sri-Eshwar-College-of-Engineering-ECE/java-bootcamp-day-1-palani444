public class BankAccount {
    int Balance = 10000;

    public void deposit() {
        int depositamount = 2000;
        System.out.println("Current Balance: " + Balance);
        System.out.println("Deposit Amount: " + depositamount);
        System.out.println("Updated Amount: " + (Balance + depositamount));
    }

    public static void main(String[] args) {
        BankAccount B = new BankAccount();
        B.deposit();
    }
}
