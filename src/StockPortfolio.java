
import java.util.ArrayList;

public class StockPortfolio {

    // Store multiple Stock objects
    ArrayList<Stock> stockList = new ArrayList<>();

    // Add a stock to portfolio
    public void addStock(Stock stock) {
        stockList.add(stock);
    }

    // Calculate total value of all stocks
    public double calculateTotalValue() {

        double totalValue = 0;

        for (Stock stock : stockList) {
            totalValue += stock.calculateStockValue();
        }

        return totalValue;
    }

    // Display complete stock report
    public void printStockReport() {

        System.out.println("\n========== STOCK REPORT ==========");

        for (Stock stock : stockList) {
            stock.displayStock();
        }

        System.out.println("Total Portfolio Value: Rs. "
                + calculateTotalValue());

        System.out.println("=================================");
    }
}

