public class Methods {

    public static int calculateTotal(int[] transactions) {
        int total = 0;
        for (int transaction : transactions) {
            total += transaction;
        }
        return total;
    }

    public static double calculateAverage(int[] transactions) {
        return (double) calculateTotal(transactions) / transactions.length;
    }

    public static boolean isHighRisk(int amount) {
        return amount >= 10000;
    }

    public static int countHighRisk(int[] transactions) {
        int count = 0;
        for (int transaction : transactions) {
            if (isHighRisk(transaction)) {
                count++;
            }
        }
        return count;
    }

    public static int findLargest(int[] transactions) {
        int largest = transactions[0];

        for (int transaction : transactions) {
            if (transaction > largest) {
                largest = transaction;
            }
        }
        return largest;
    }

    public static void main(String[] args) {
        int[] transactions = {500, 12000, 3000, 15000, 200, 7500};

        System.out.println("Total transactions: " + transactions.length);
        System.out.println("Total transaction value: $" + calculateTotal(transactions));
        System.out.printf("Average transaction value: $%.2f%n", calculateAverage(transactions));
        System.out.println("High-risk transactions: " + countHighRisk(transactions));
        System.out.println("Largest transaction: $" + findLargest(transactions));
    }
}
