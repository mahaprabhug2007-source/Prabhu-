import java.util.*;

class Stock {
    String name;
    double price;

    Stock(String name, double price) {
        this.name = name;
        this.price = price;
    }
}

class Portfolio {
    Map<String, Integer> holdings = new HashMap<>();

    void buyStock(String stock, int qty) {
        holdings.put(stock, holdings.getOrDefault(stock, 0) + qty);
    }

    void sellStock(String stock, int qty) {
        if (holdings.containsKey(stock)) {
            holdings.put(stock, holdings.get(stock) - qty);
        }
    }

    void showPortfolio() {
        System.out.println("Your Portfolio:");
        for (String s : holdings.keySet()) {
            System.out.println(s + " : " + holdings.get(s) + " shares");
        }
    }
}

public class StockTradingPlatform {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Stock s1 = new Stock("TATA", 750);
        Stock s2 = new Stock("INFY", 1400);

        Portfolio p = new Portfolio();

        while (true) {

            System.out.println("\n1.Buy Stock");
            System.out.println("2.Sell Stock");
            System.out.println("3.View Portfolio");
            System.out.println("4.Exit");

            int ch = sc.nextInt();

            switch (ch) {

                case 1:
                    System.out.println("Enter stock name:");
                    String b = sc.next();
                    System.out.println("Enter quantity:");
                    int q = sc.nextInt();
                    p.buyStock(b, q);
                    break;

                case 2:
                    System.out.println("Enter stock name:");
                    String s = sc.next();
                    System.out.println("Enter quantity:");
                    int q2 = sc.nextInt();
                    p.sellStock(s, q2);
                    break;

                case 3:
                    p.showPortfolio();
                    break;

                case 4:
                    System.exit(0);
            }
        }
    }
}