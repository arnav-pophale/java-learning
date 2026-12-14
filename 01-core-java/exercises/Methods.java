public class Methods {

    int[] transactions = {500, 12000, 3000, 15000, 200, 7500};

    public static int calculateTotal(int[] transactions)
    {
        int total = 0;
        for (int transaction : transactions) 
        {
            total += transaction;
        }
        return total;
    }

    public static double calculateAverage(int[] transactions)
    {
        int total = calculateTotal(transactions);
        return (double) total / transactions.length;
    }

    public static boolean isHighRisk(int amount)
    {
        return amount >= 10000;
    }

    public static int countHighRisk(int[] transactions)
    {
        int count = 0;
        for (int transaction : transactions) 
        {
            if (isHighRisk(transaction)) 
            {
                count++;
            }
        }
        return count;
    }

    public static int findLargest(int[] transactions)
    {
        int largest = 0;
        for (int transaction : transactions) 
        {
            if (transaction > largest) 
            {
                largest = transaction;
            }
        }
        return largest;
    }
    public static void main(String[] args) 
    {
       calculateTotal(new int[]{500, 12000, 3000, 15000, 200, 7500});
       calculateAverage(new int[]{500, 12000, 3000, 15000, 200, 7500});
       countHighRisk(new int[]{500, 12000, 3000, 15000, 200, 7500});
       findLargest(new int[]{500, 12000, 3000, 15000, 200, 7500});
       System.out.println("Total transactions: " + new int[]{500, 12000, 3000, 15000, 200, 7500}.length);
       System.out.println("Total transaction value: $" + calculateTotal(new int[]{500, 12000, 3000, 15000, 200, 7500}));
       System.out.println("Average transaction value: $" + String.format("%.2f", calculateAverage(new int[]{500, 12000, 3000, 15000, 200, 7500})));
       System.out.println("High-risk transactions: " + countHighRisk(new int[]{500, 12000, 3000, 15000, 200, 7500}));
       System.out.println("Largest transaction: $" + findLargest(new int[]{500, 12000, 3000, 15000, 200, 7500}));
       }

    }

/*
 * Final Core Java Exercise - Transaction Analysis System
 *
 * Transaction data:
 * {500, 12000, 3000, 15000, 200, 7500}
 *
 * Required Methods:
 *
 * 1. calculateTotal(int[] transactions)
 *    - Return type: int
 *    - Calculate the total transaction value.
 *
 * 2. calculateAverage(int[] transactions)
 *    - Return type: double
 *    - Calculate the average transaction value.
 *    - Reuse calculateTotal().
 *    - Avoid integer division.
 *
 * 3. isHighRisk(int amount)
 *    - Return type: boolean
 *    - Return true if the amount is at least $10,000.
 *
 * 4. countHighRisk(int[] transactions)
 *    - Return type: int
 *    - Count all high-risk transactions.
 *    - Reuse isHighRisk().
 *
 * 5. findLargest(int[] transactions)
 *    - Return type: int
 *    - Find the largest transaction value.
 *
 * Requirements:
 * - Declare all five methods as public static.
 * - Declare the transactions array inside main().
 * - Call the methods from main().
 * - Use enhanced for loops where appropriate.
 * - Return values instead of printing inside methods.
 * - Print all results inside main().
 * - Format the average to two decimal places.
 *
 * Expected Output:
 * Total transactions: 6
 * Total transaction value: $38200
 * Average transaction value: $6366.67
 * High-risk transactions: 2
 * Largest transaction: $15000
 */

