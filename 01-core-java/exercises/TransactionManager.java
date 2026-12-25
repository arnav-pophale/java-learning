import java.util.ArrayList;

class Transaction {
    private String id;
    private double amount;

    public Transaction(String id, double amount) {
        this.id = id;
        this.amount = amount;
    }

    public String getId() {
        return id;
    }

    public double getAmount() {
        return amount;
    }
}

public class TransactionManager {
    private ArrayList<Transaction> transactions;

    public TransactionManager() {
        transactions = new ArrayList<>();
    }

    public void addTransaction(Transaction transaction) {
        transactions.add(transaction);
    }

    public double getTotalAmount() {
        double total = 0;

        for (Transaction transaction : transactions) {
            total += transaction.getAmount();
        }

        return total;
    }

    public static void main(String[] args) {
        TransactionManager manager = new TransactionManager();

        manager.addTransaction(new Transaction("TX001", 150.00));
        manager.addTransaction(new Transaction("TX002", 250.00));
        manager.addTransaction(new Transaction("TX003", 100.00));

        System.out.println("Total amount: $" + manager.getTotalAmount());
    }
}