import java.util.*;

class Stock {
    String symbol;
    double price;

    Stock(String symbol, double price) {
        this.symbol = symbol;
        this.price = price;
    }
}

class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();
    double balance = 10000;

    void buyStock(Stock stock, int qty) {
        double cost = stock.price * qty;

        if (cost > balance) {
            System.out.println(" Not enough balance");
            return;
        }

        holdings.put(stock.symbol,
                holdings.getOrDefault(stock.symbol, 0) + qty);
        balance -= cost;

        System.out.println(" Bought " + qty + " shares of " + stock.symbol);
    }

    void sellStock(Stock stock, int qty) {
        int owned = holdings.getOrDefault(stock.symbol, 0);

        if (qty > owned) {
            System.out.println(" Not enough shares to sell");
            return;
        }

        owned -= qty;

        if (owned == 0)
            holdings.remove(stock.symbol);
        else
            holdings.put(stock.symbol, owned);

        balance += stock.price * qty;

        System.out.println(" Sold " + qty + " shares of " + stock.symbol);
    }

    void showPortfolio() {
        System.out.println("\n--- Portfolio ---");
        if (holdings.isEmpty()) {
            System.out.println("No stocks owned");
        } else {
            for (String s : holdings.keySet()) {
                System.out.println(s + " : " + holdings.get(s) + " shares");
            }
        }
        System.out.println("Balance: $" + balance);
    }
}

public class StockTradingSimulation {

    static List<Stock> market = new ArrayList<>();

    static Stock findStock(String symbol) {
        for (Stock s : market) {
            if (s.symbol.equalsIgnoreCase(symbol))
                return s;
        }
        return null;
    }

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        market.add(new Stock("AAPL", 150));
        market.add(new Stock("GOOG", 2800));
        market.add(new Stock("TSLA", 700));

        Portfolio portfolio = new Portfolio();

        while (true) {
            System.out.println("\n1. View Market");
            System.out.println("2. Buy Stock");
            System.out.println("3. Sell Stock");
            System.out.println("4. View Portfolio");
            System.out.println("5. Exit");

            System.out.print("Choose option: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.println("\n--- Market Data ---");
                for (Stock s : market) {
                    System.out.println(s.symbol + " : $" + s.price);
                }

            } else if (choice == 2) {
                System.out.println("\n--- Market Data ---");
                for (Stock s : market) {
                    System.out.println(s.symbol + " : $" + s.price);
                }

                System.out.print("Enter stock symbol: ");
                String symbol = sc.next();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                Stock stock = findStock(symbol);
                if (stock != null)
                    portfolio.buyStock(stock, qty);
                else
                    System.out.println(" Stock not found");

            } else if (choice == 3) {
                System.out.print("Enter stock symbol: ");
                String symbol = sc.next();
                System.out.print("Enter quantity: ");
                int qty = sc.nextInt();

                Stock stock = findStock(symbol);
                if (stock != null)
                    portfolio.sellStock(stock, qty);
                else
                    System.out.println(" Stock not found");

            } else if (choice == 4) {
                portfolio.showPortfolio();

            } else if (choice == 5) {
                System.out.println("Exiting system...");
                break;
            }
        }
        sc.close();
    }
}
