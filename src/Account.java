public class Account {

    private double balance;

    public Account(double initialBalance) {
        balance = initialBalance;
    }

    public void debit(double debitAmount) {

        if (debitAmount > balance) {
            System.out.println("Debit amount exceeded account balance.");
        } else {
            balance = balance - debitAmount;
            System.out.println("Debit successful.");
        }
    }

    public double getBalance() {
        return balance;
    }
}