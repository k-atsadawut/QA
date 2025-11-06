
import java.util.Scanner;
import java.util.logging.Logger;

public class Commission_Fix1 {
    private static final Logger logger = Logger.getLogger(Commission_Fix1.class.getName());

    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        int locks;
        int stocks;
        int barrels;

        double lockPrice;
        double stockPrice;
        double barrelPrice;

        int totalLocks;
        int totalStocks;
        int totalBarrels;

        double lockSales;
        double stockSales;
        double barrelSales;

        double sales;
        double commission;

        lockPrice = 45.0;
        stockPrice = 30.0;
        barrelPrice = 25.0;

        totalLocks = 0;
        totalStocks = 0;
        totalBarrels = 0;

        logger.info("Enter number of locks (-1 to end): ");
        locks = input.nextInt();

        while (locks != -1) {
            logger.info("Enter number of stocks and barrels: ");
            stocks = input.nextInt();
            barrels = input.nextInt();

            totalLocks += locks;
            totalStocks += stocks;
            totalBarrels += barrels;

            logger.info("Enter number of locks (-1 to end): ");
            locks = input.nextInt();
        }

        logger.info("Locks sold: " + totalLocks);
        logger.info("Stocks sold: " + totalStocks);
        logger.info("Barrels sold: " + totalBarrels);

        lockSales = lockPrice * totalLocks;
        stockSales = stockPrice * totalStocks;
        barrelSales = barrelPrice * totalBarrels;

        sales = lockSales + stockSales + barrelSales;
        logger.info("Total sales: $" + sales);

        commission = 0.0;
        if (sales >= 1800.0) {
            commission = 0.10 * 1000.0 + 0.15 * 800.0 + 0.20 * (sales - 1800.0);
        } else if (sales >= 1000.0) {
            commission = 0.10 * 1000.0 + 0.15 * (sales - 1000.0);
        } else {
            commission = 0.10 * sales;
        }

        logger.info("Commission is $" + commission);
        input.close();
    }
}
