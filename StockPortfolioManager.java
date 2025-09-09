import java.util.*;
import java.io.*;

// Stock class to hold stock information
class Stock implements Serializable {
    private String name;
    private int quantity;
    private double buyPrice;
    private double currentPrice;

    public Stock(String name, int quantity, double buyPrice, double currentPrice) {
        this.name = name;
        this.quantity = quantity;
        this.buyPrice = buyPrice;
        this.currentPrice = currentPrice;
    }

    public double getInvestment() {
        return quantity * buyPrice;
    }

    public double getCurrentValue() {
        return quantity * currentPrice;
    }

    public double getProfitLoss() {
        return getCurrentValue() - getInvestment();
    }

    @Override
    public String toString() {
        return name + " | Quantity: " + quantity + " | Buy Price: " + buyPrice +
               " | Current Price: " + currentPrice + " | P/L: " + getProfitLoss();
    }
}

// Portfolio class to manage multiple stocks
class Portfolio implements Serializable {
    private String owner;
    private ArrayList<Stock> stocks;

    public Portfolio(String owner) {
        this.owner = owner;
        stocks = new ArrayList<>();
    }

    public void addStock(Stock stock) {
        stocks.add(stock);
    }

    public void viewPortfolio() {
        System.out.println("Portfolio of " + owner + ":");
        for (Stock stock : stocks) {
            System.out.println(stock);
        }
    }

    public double totalInvestment() {
        double total = 0;
        for (Stock stock : stocks) total += stock.getInvestment();
        return total;
    }

    public double totalCurrentValue() {
        double total = 0;
        for (Stock stock : stocks) total += stock.getCurrentValue();
        return total;
    }

    public double totalProfitLoss() {
        return totalCurrentValue() - totalInvestment();
    }
}

// Main class
public class StockPortfolioManager {
    private static Scanner sc = new Scanner(System.in);
    private static Portfolio portfolio;

    public static void main(String[] args) {
        System.out.print("Enter portfolio owner name: ");
        String owner = sc.nextLine();
        portfolio = new Portfolio(owner);

        boolean running = true;
        while (running) {
            System.out.println("\n1. Add Stock\n2. View Portfolio\n3. Portfolio Summary\n4. Save & Exit");
            System.out.print("Choose option: ");
            int choice = sc.nextInt();
            sc.nextLine(); // consume newline

            switch (choice) {
                case 1 -> addStock();
                case 2 -> portfolio.viewPortfolio();
                case 3 -> showSummary();
                case 4 -> {
                    savePortfolio();
                    running = false;
                }
                default -> System.out.println("Invalid option! Try again.");
            }
        }
    }

    private static void addStock() {
        System.out.print("Enter stock name: ");
        String name = sc.nextLine();
        System.out.print("Enter quantity: ");
        int qty = sc.nextInt();
        System.out.print("Enter buy price: ");
        double buyPrice = sc.nextDouble();
        System.out.print("Enter current price: ");
        double currentPrice = sc.nextDouble();
        sc.nextLine(); // consume newline

        Stock stock = new Stock(name, qty, buyPrice, currentPrice);
        portfolio.addStock(stock);
        System.out.println("Stock added successfully!");
    }

    private static void showSummary() {
        System.out.println("\n--- Portfolio Summary ---");
        System.out.println("Total Investment: " + portfolio.totalInvestment());
        System.out.println("Total Current Value: " + portfolio.totalCurrentValue());
        System.out.println("Total Profit/Loss: " + portfolio.totalProfitLoss());
    }

    private static void savePortfolio() {
        try (ObjectOutputStream out = new ObjectOutputStream(new FileOutputStream("portfolio.dat"))) {
            out.writeObject(portfolio);
            System.out.println("Portfolio saved successfully!");
        } catch (IOException e) {
            System.out.println("Error saving portfolio: " + e.getMessage());
        }
    }
}
