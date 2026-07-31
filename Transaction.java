import java.time.LocalDateTime;
import java.time.format.DateTimeFormatter;

public class Transaction {

    private String transactionId;
    private String accountNumber;
    private TransactionType transactionType;
    private double amount;
    private String dateTime;

    // Constructor
    public Transaction(String transactionId, String accountNumber,
                       TransactionType transactionType, double amount) {

        this.transactionId = transactionId;
        this.accountNumber = accountNumber;
        this.transactionType = transactionType;
        this.amount = amount;

        DateTimeFormatter formatter =
                DateTimeFormatter.ofPattern("dd-MM-yyyy HH:mm:ss");

        this.dateTime = LocalDateTime.now().format(formatter);
    }

    // Getters
    public String getTransactionId() {
        return transactionId;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public TransactionType getTransactionType() {
        return transactionType;
    }

    public double getAmount() {
        return amount;
    }

    public String getDateTime() {
        return dateTime;
    }

    // Display Transaction
    public void displayTransaction() {

        System.out.println("\n========== Transaction ==========");
        System.out.println("Transaction ID : " + transactionId);
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Type           : " + transactionType);
        System.out.println("Amount         : ₹" + amount);
        System.out.println("Date & Time    : " + dateTime);
        System.out.println("=================================");
    }
}