import java.io.*;
import java.util.*;

public class StockAccount {

    private ArrayList<CompanyShares> sharesList = new ArrayList<>();
    private final String fileName;

    public StockAccount(String fileName) {
        this.fileName = fileName;
        load();
    }

    // Load stock details from file
    private void load() {

        File file = new File(fileName);

        if (!file.exists()) {
            System.out.println("Stock data file not found. Starting with empty account.");
            return;
        }

        try (Scanner scanner = new Scanner(file)) {

            while (scanner.hasNext()) {

                String symbol = scanner.next();
                int quantity = scanner.nextInt();

                sharesList.add(new CompanyShares(symbol, quantity));
            }

        } catch (Exception e) {
            System.out.println("Error reading stock file: " + e.getMessage());
        }
    }

    // Calculate stock value
    public double valueOf(String symbol, double sharePrice) {

        for (CompanyShares shares : sharesList) {

            if (shares.getStockSymbol().equalsIgnoreCase(symbol)) {
                return shares.valueOf(sharePrice);
            }
        }

        return 0;
    }

    // Buy shares
    public void buy(String symbol, int quantity) {

        for (CompanyShares shares : sharesList) {

            if (shares.getStockSymbol().equalsIgnoreCase(symbol)) {
                shares.setNumberOfShares(
                        shares.getNumberOfShares() + quantity);
                return;
            }
        }

        sharesList.add(new CompanyShares(symbol, quantity));
    }

    // Sell shares
    public void sell(String symbol, int quantity) {

        for (CompanyShares shares : sharesList) {

            if (shares.getStockSymbol().equalsIgnoreCase(symbol)) {

                if (quantity > 0 && quantity <= shares.getNumberOfShares()) {
                    shares.setNumberOfShares(
                            shares.getNumberOfShares() - quantity);
                } else {
                    System.out.println("Invalid quantity or insufficient shares.");
                }

                return;
            }
        }

        System.out.println("Stock symbol not found.");
    }

    // Save updated stock details
    public void save() {

        try (PrintWriter writer = new PrintWriter(new FileWriter(fileName))) {

            for (CompanyShares shares : sharesList) {
                writer.println(
                        shares.getStockSymbol() + " "
                                + shares.getNumberOfShares());
            }

            System.out.println("Stock data saved successfully.");

        } catch (IOException e) {
            System.out.println("Error saving stock data: " + e.getMessage());
        }
    }

    // Print stock report
    public void printReport() {

        System.out.println("\n========== STOCK ACCOUNT REPORT ==========");

        for (CompanyShares shares : sharesList) {
            System.out.println("Stock Symbol: " + shares.getStockSymbol());
            System.out.println("Number of Shares: " + shares.getNumberOfShares());
            System.out.println("Transaction Date: " + shares.getTransactionDate());
            System.out.println("------------------------------------------");
        }
    }
}