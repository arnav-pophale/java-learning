public class Arrays {
    public static void main(String[] args) {
       int[] transactions = {500, 12000, 3000, 15000, 200, 7500};
       int transactionValue = 0;
       int highRiskTransactions = 0;
       int largestTransaction = 0;
       double averageTransactionValue = 0.0;

       for (int amnt : transactions) {
           transactionValue += amnt;
           if (amnt >= 10000) {
               highRiskTransactions++;
           }
           if (amnt > largestTransaction) {
               largestTransaction = amnt;
           }
       }
       averageTransactionValue = (double) transactionValue / transactions.length;

       System.out.println("Total Transactions: " + transactions.length);
       System.out.println("Total transaction value: $" + transactionValue);
       System.out.println("Average transaction value: $" + String.format("%.2f", averageTransactionValue));
       System.out.println("High-risk transactions: " + highRiskTransactions);
       System.out.println("Largest transaction: $" + largestTransaction);

       }

    }



/* 
Expected Output:
Total transactions: 6
Total transaction value: $38200
Average transaction value: $6366.67
High-risk transactions: 2
Largest transaction: $15000 
*/