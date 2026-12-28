public class StockAccountTest {

    public static void main(String[] args) {

        StockAccount account = new StockAccount("stocks.txt");

        System.out.println("\nInitial Stock Details:");
        account.printReport();

        System.out.println("\nValue of TCS shares at Rs. 3500:");
        System.out.println("Rs. " + account.valueOf("TCS", 3500));

        System.out.println("\nBuying 5 more TCS shares...");
        account.buy("TCS", 5);

        System.out.println("\nSelling 3 INFY shares...");
        account.sell("INFY", 3);

        System.out.println("\nUpdated Stock Details:");
        account.printReport();

        account.save();
    }
}