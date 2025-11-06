import java.util.Scanner;

public class Commission_PerEmployee {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);

        double lockPrice = 45.0;
        double stockPrice = 30.0;
        double barrelPrice = 25.0;

        String choice = "yes";
        input.nextLine(); // เคลียร์ buffer

        int employeeCount = 1; // นับจำนวนพนักงาน

        while (choice.equalsIgnoreCase("yes")) {
            System.out.println("\n----------------------------------------------");
            System.out.println("Enter sales data for Employee #" + employeeCount);

            // รับข้อมูลแต่ละชุด
            int locks = getValidInput(input, "Enter number of locks (1<=locks<=70): ", 1, 70);
            int stocks = getValidInput(input, "Enter number of stocks (1<=stocks<=80): ", 1, 80);
            int barrels = getValidInput(input, "Enter number of barrels (1<=barrels<=90): ", 1, 90);

            // คำนวณยอดขายและคอมมิชชั่นของชุดนี้
            double lockSales = lockPrice * locks;
            double stockSales = stockPrice * stocks;
            double barrelSales = barrelPrice * barrels;
            double sales = lockSales + stockSales + barrelSales;

            double commission;
            if (sales >= 1800.0) {
                commission = 0.10 * 1000.0 + 0.15 * 800.0 + 0.20 * (sales - 1800.0);
            } else if (sales >= 1000.0) {
                commission = 0.10 * 1000.0 + 0.15 * (sales - 1000.0);
            } else {
                commission = 0.10 * sales;
            }

            // แสดงผลทันที
            System.out.println("\nSales Summary for Employee #" + employeeCount);
            System.out.println("----------------------------------------------");
            System.out.printf("Locks sold:     %d @ $%.2f each = $%.2f%n", locks, lockPrice, lockSales);
            System.out.printf("Stocks sold:    %d @ $%.2f each = $%.2f%n", stocks, stockPrice, stockSales);
            System.out.printf("Barrels sold:   %d @ $%.2f each = $%.2f%n", barrels, barrelPrice, barrelSales);
            System.out.println("----------------------------------------------");
            System.out.printf("Total Sales:                    $%.2f%n", sales);
            System.out.printf("Commission Earned:              $%.2f%n", commission);
            System.out.println("----------------------------------------------");

            // ถามว่าจะเพิ่มพนักงานอีกไหม
            System.out.print("\nDo you want to enter sales data for another employee? (yes/no): ");
            choice = input.nextLine().trim();
            while (!choice.equalsIgnoreCase("yes") && !choice.equalsIgnoreCase("no")) {
                System.out.print("⚠ Invalid input. Please type 'yes' or 'no': ");
                choice = input.nextLine().trim();
            }

            employeeCount++;
        }

        System.out.println("\nAll employees processed. Program finished.");
        input.close();
    }

    // ฟังก์ชันตรวจสอบค่าที่กรอก รองรับทศนิยม ปัดค่าตามกฎ ตรวจสอบ negative / out of range
    public static int getValidInput(Scanner input, String message, int min, int max) {
        int value = 0;
        boolean valid = false;

        while (!valid) {
            System.out.print(message);
            String line = input.nextLine().trim();

            if (line.isEmpty()) {
                System.out.println("⚠ Input cannot be empty. Please enter a number.");
                continue;
            }

            try {
                double temp = Double.parseDouble(line);
                value = (int) Math.round(temp);

                if (value < 0) {
                    System.out.println("⚠ Negative number is not allowed. Please enter a positive number.");
                } else if (value < min || value > max) {
                    System.out.printf("⚠ Out of range! Please enter a value between %d and %d.%n", min, max);
                } else {
                    valid = true;
                }

            } catch (NumberFormatException e) {
                System.out.println("⚠ Invalid input. Please enter a number (no letters or symbols).");
            }
        }

        return value;
    }
}
