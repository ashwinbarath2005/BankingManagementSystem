import java.io.BufferedWriter;
import java.io.FileWriter;
import java.io.IOException;

public class FileManager {

    private static final String ACCOUNT_FILE = "data/accounts.txt";
    private static final String TRANSACTION_FILE = "data/transactions.txt";

    // Save Account
    public static void saveAccount(Account account) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(ACCOUNT_FILE, true))) {

            writer.write(
                    account.getAccountNumber() + "," +
                    account.getCustomer().getCustomerId() + "," +
                    account.getCustomer().getName() + "," +
                    account.getCustomer().getAge() + "," +
                    account.getCustomer().getPhone() + "," +
                    account.getCustomer().getAddress() + "," +
                    account.getBalance()
            );

            writer.newLine();

        } catch (IOException e) {

            System.out.println("Error saving account!");

        }

    }

    // Save Transaction
    public static void saveTransaction(Transaction transaction) {

        try (BufferedWriter writer = new BufferedWriter(new FileWriter(TRANSACTION_FILE, true))) {

            writer.write(
                    transaction.getTransactionId() + "," +
                    transaction.getAccountNumber() + "," +
                    transaction.getTransactionType() + "," +
                    transaction.getAmount() + "," +
                    transaction.getDateTime()
            );

            writer.newLine();

        } catch (IOException e) {

            System.out.println("Error saving transaction!");

        }

    }

}