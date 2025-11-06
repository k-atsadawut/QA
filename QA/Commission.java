import java.util.Scanner;

public class Commission {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        int locks, stocks, barrels;
        double lockPrice, stockPrice, barrelPrice;
        int totalLocks, totalStocks, totalBarrels;
        double lockSales, stockSales, barrelSales;
        double sales, commission;

        lockPrice = 45.0;
        stockPrice = 30.0;
        barrelPrice = 25.0;

        totalLocks = 0;
        totalStocks = 0;
        totalBarrels = 0;

        System.out.print("Enter locks: ");
        locks = input.nextInt();

        while (!(locks == -1)) {   // loop condition uses -1 to indicate end of data
            System.out.print("Enter stocks and barrels: ");
            stocks = input.nextInt();
            barrels = input.nextInt();

            totalLocks = totalLocks + locks;
            totalStocks = totalStocks + stocks;
            totalBarrels = totalBarrels + barrels;

            System.out.print("Enter locks (-1 to end): ");
            locks = input.nextInt();
        }

        System.out.println("Locks sold: " + totalLocks);
        System.out.println("Stocks sold: " + totalStocks);
        System.out.println("Barrels sold: " + totalBarrels);

        lockSales = lockPrice * totalLocks;
        stockSales = stockPrice * totalStocks;
        barrelSales = barrelPrice * totalBarrels;
        sales = lockSales + stockSales + barrelSales;

        System.out.println("Total sales: " + sales);

        if (sales >= 1800.0) {
            commission = 0.10 * 1000.0;
            commission = commission + 0.15 * 800.0;
            commission = commission + 0.20 * (sales - 1800.0);
        } else if (sales >= 1000.0) {
            commission = 0.10 * 1000.0;
            commission = commission + 0.15 * (sales - 1000.0);
        } else {
            commission = 0.10 * sales;
        }

        System.out.println("Commission is $" + commission);
        input.close();
    }
}
