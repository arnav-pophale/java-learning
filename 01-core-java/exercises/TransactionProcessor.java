public class TransactionProcessor {

    public static void main(String[] args) {

        double balance = 5000.00;
        double transactionAmount = 250.00;
        boolean verified = true;

        if (!verified) {
            System.out.println("Transaction failed: Unverified.");
        }
        else if (transactionAmount <= 0) {
            System.out.println("Transaction failed: Invalid amount.");
        }
        else if (transactionAmount > balance) {
            System.out.println("Transaction failed: Insufficient funds.");
        }
        else {
            balance -= transactionAmount;
            System.out.println("Transaction successful. New balance: " + balance);

            if (balance < 1000) {
                System.out.println("Warning: Your balance is low.");
            }
            else {
                System.out.println("Your balance is sufficient.");
            }
        }
    }
}