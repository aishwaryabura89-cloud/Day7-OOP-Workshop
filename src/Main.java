
import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner scanner = new Scanner(System.in);

        StockPortfolio portfolio = new StockPortfolio();

        System.out.println("===== STOCK ACCOUNT MANAGEMENT =====");

        System.out.print("Enter number of stocks: ");
        int numberOfStocks = scanner.nextInt();

        for (int i = 1; i <= numberOfStocks; i++) {

            System.out.println("\nEnter details for Stock " + i);

            System.out.print("Enter stock name: ");
            String stockName = scanner.next();

            System.out.print("Enter number of shares: ");
            int numberOfShares = scanner.nextInt();

            System.out.print("Enter share price: ");
            double sharePrice = scanner.nextDouble();

            Stock stock = new Stock(
                    stockName, numberOfShares, sharePrice);

            portfolio.addStock(stock);
        }

        portfolio.printStockReport();

        scanner.close();
    }
}
