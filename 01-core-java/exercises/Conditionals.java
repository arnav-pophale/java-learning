public class Conditionals {
    public static void main(String[] args) {
        double transactionAmount = 7500.00;
        boolean verified = true;

        if (!verified) {
            System.out.println("Transaction Declined: User not verified.");
        } else if (transactionAmount >= 10000) {
            System.out.println("High Risk Transaction");
        } else if (transactionAmount >= 5000) {
            System.out.println("Moderate Risk Transaction");
        } else {
            System.out.println("Low Risk Transaction");
        }
    }
}