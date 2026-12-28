public class AccountTest {

    public static void main(String[] args) {

        Account account = new Account(1000);

        System.out.println("Initial Balance: Rs. " + account.getBalance());

        account.debit(500);
        System.out.println("Current Balance: Rs. " + account.getBalance());

        account.debit(700);
        System.out.println("Current Balance: Rs. " + account.getBalance());
    }
}