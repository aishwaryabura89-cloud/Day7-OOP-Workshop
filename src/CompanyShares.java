import java.time.LocalDateTime;

public class CompanyShares {

    private String stockSymbol;
    private int numberOfShares;
    private LocalDateTime transactionDate;

    public CompanyShares(String stockSymbol, int numberOfShares) {
        this.stockSymbol = stockSymbol;
        this.numberOfShares = numberOfShares;
        this.transactionDate = LocalDateTime.now();
    }

    public String getStockSymbol() {
        return stockSymbol;
    }

    public int getNumberOfShares() {
        return numberOfShares;
    }

    public void setNumberOfShares(int numberOfShares) {
        this.numberOfShares = numberOfShares;
        this.transactionDate = LocalDateTime.now();
    }

    public LocalDateTime getTransactionDate() {
        return transactionDate;
    }

    public double valueOf(double sharePrice) {
        return numberOfShares * sharePrice;
    }
}