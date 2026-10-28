public class SalesReport {
    public static void main(String[] args) {
        double[] sales = {1200.0, 950.5, 1430.0, 870.0, 1610.5, 1100.0};
        System.out.printf("Total: %.2f%n", total(sales));
        System.out.printf("Average: %.2f%n", average(sales));
        System.out.println("Best month: " + (bestMonth(sales) + 1));
        System.out.println("Months above 1000: " + countAbove(sales, 1000));
        System.out.println("Months to reach 3000: " + monthsToReach(sales, 3000));
        System.out.println("Months to reach 10000: " + monthsToReach(sales, 10000));
    }

    static double total(double[] sales) {
        double sum = 0;
        for(double s : sales) {
            sum = sum + s;
        }
        return sum;
    }

    static double average(double[] sales) {
        return total(sales) / sales.length;
    }

    static int bestMonth(double[] sales) {
        int best = 0;
        for(int i = 1; i < sales.length; i++) {
            if(sales[i] > sales[best]) {
                best = i;
            }
        }
        return best;
    }

    static int countAbove(double[] sales, double limit) {
        int count = 0;
        for(double s : sales){
            if(s > limit) {
                count = count + 1;
            }
        }
        return count;
    }

    static int monthsToReach(double[] sales, double goal) {
        int month = 0;
        double sum = 0;
        while (month < sales.length && sum < goal) {
            sum = sum + sales[month];
            month ++;
        }
        if (sum >= goal) {
            return month;
        } else {
            return -1;
        }
    }
}
