
public class Stock {

    // Instance variables
    String stockName;
    int numberOfShares;
    double sharePrice;

    // Constructor
    public Stock(String stockName, int numberOfShares, double sharePrice) {
        this.stockName = stockName;
        this.numberOfShares = numberOfShares;
        this.sharePrice = sharePrice;
    }

    // Calculate individual stock value
    public double calculateStockValue() {
        return numberOfShares * sharePrice;
    }

    // Display stock details
    public void displayStock() {
        System.out.println("Stock Name: " + stockName);
        System.out.println("Number of Shares: " + numberOfShares);
        System.out.println("Share Price: Rs. " + sharePrice);
        System.out.println("Stock Value: Rs. " + calculateStockValue());
        System.out.println("--------------------------------");
    }
}
