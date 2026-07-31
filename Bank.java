import java.util.ArrayList;
import java.util.HashMap;

public class Bank {

    private HashMap<String, Account> accounts;
    private ArrayList<Transaction> transactions;

    private int accountCounter;
    private int customerCounter;
    private int transactionCounter;

    public Bank() {

        accounts = new HashMap<>();
        transactions = new ArrayList<>();

        accountCounter = 100000001;
        customerCounter = 1;
        transactionCounter = 1001;
    }

    // Generate Account Number
    private String generateAccountNumber() {
        return String.valueOf(accountCounter++);
    }

    // Generate Customer ID
    private String generateCustomerId() {
        return "C" + String.format("%03d", customerCounter++);
    }

    // Generate Transaction ID
    private String generateTransactionId() {
        return "TXN" + transactionCounter++;
    }

    // Create Account
    public void createAccount(String name, int age,
                              String phone, String address,
                              int pin, double openingBalance) {

        if (!Validation.isValidName(name)) {
            System.out.println("Invalid Name.");
            return;
        }

        if (!Validation.isValidAge(age)) {
            System.out.println("Invalid Age.");
            return;
        }

        if (!Validation.isValidPhone(phone)) {
            System.out.println("Invalid Phone Number.");
            return;
        }

        if (!Validation.isValidPin(pin)) {
            System.out.println("Invalid PIN.");
            return;
        }

        if (!Validation.isValidAmount(openingBalance)) {
            System.out.println("Invalid Opening Balance.");
            return;
        }

        String customerId = generateCustomerId();
        String accountNumber = generateAccountNumber();

        Customer customer = new Customer(
                customerId,
                name,
                age,
                phone,
                address
        );

        Account account = new Account(
                accountNumber,
                customer,
                openingBalance,
                pin
        );

        accounts.put(accountNumber, account);

        Transaction transaction = new Transaction(
                generateTransactionId(),
                accountNumber,
                TransactionType.DEPOSIT,
                openingBalance
        );

        transactions.add(transaction);

        FileManager.saveAccount(account);
        FileManager.saveTransaction(transaction);

        System.out.println("\n==================================");
        System.out.println("Account Created Successfully");
        System.out.println("Customer ID   : " + customerId);
        System.out.println("Account Number: " + accountNumber);
        System.out.println("Opening Balance: ₹" + openingBalance);
        System.out.println("==================================");
    }
        // Customer Login
    public Account login(String accountNumber, int pin) {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account Not Found.");
            return null;
        }

        if (account.getPin() != pin) {
            System.out.println("Invalid PIN.");
            return null;
        }

        System.out.println("Login Successful.");
        return account;
    }

    // Deposit Money
    public void deposit(String accountNumber, double amount) {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account Not Found.");
            return;
        }

        if (!Validation.isValidAmount(amount)) {
            System.out.println("Invalid Amount.");
            return;
        }

        account.deposit(amount);

        Transaction transaction = new Transaction(
                generateTransactionId(),
                accountNumber,
                TransactionType.DEPOSIT,
                amount
        );

        transactions.add(transaction);

        FileManager.saveTransaction(transaction);

        System.out.println("Current Balance : ₹" + account.getBalance());

    }

    // Withdraw Money
    public void withdraw(String accountNumber, double amount) {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account Not Found.");
            return;
        }

        if (!Validation.isValidAmount(amount)) {
            System.out.println("Invalid Amount.");
            return;
        }

        if (account.withdraw(amount)) {

            Transaction transaction = new Transaction(
                    generateTransactionId(),
                    accountNumber,
                    TransactionType.WITHDRAW,
                    amount
            );

            transactions.add(transaction);

            FileManager.saveTransaction(transaction);

            System.out.println("Current Balance : ₹" + account.getBalance());
        }

    }
        // Transfer Money
    public void transfer(String fromAccount,
                         String toAccount,
                         double amount) {

        Account sender = accounts.get(fromAccount);
        Account receiver = accounts.get(toAccount);

        if (sender == null) {
            System.out.println("Sender Account Not Found.");
            return;
        }

        if (receiver == null) {
            System.out.println("Receiver Account Not Found.");
            return;
        }

        if (!Validation.isValidAmount(amount)) {
            System.out.println("Invalid Amount.");
            return;
        }

        if (sender.withdraw(amount)) {

            receiver.deposit(amount);

            Transaction transaction = new Transaction(
                    generateTransactionId(),
                    fromAccount,
                    TransactionType.TRANSFER,
                    amount
            );

            transactions.add(transaction);

            FileManager.saveTransaction(transaction);

            System.out.println("Transfer Successful.");
            System.out.println("From Account : " + fromAccount);
            System.out.println("To Account   : " + toAccount);
            System.out.println("Amount       : ₹" + amount);

        }

    }

    // Check Balance
    public void checkBalance(String accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account Not Found.");
            return;
        }

        System.out.println("--------------------------------");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Available Balance : ₹" + account.getBalance());
        System.out.println("--------------------------------");

    }

    // View Account Details
    public void viewAccount(String accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account == null) {
            System.out.println("Account Not Found.");
            return;
        }

        account.displayAccount();

    }

    // Transaction History
    public void transactionHistory(String accountNumber) {

        boolean found = false;

        System.out.println("\n========== Transaction History ==========");

        for (Transaction transaction : transactions) {

            if (transaction.getAccountNumber().equals(accountNumber)) {

                transaction.displayTransaction();
                found = true;

            }

        }

        if (!found) {

            System.out.println("No Transactions Found.");

        }

    }
        // Get All Accounts
    public HashMap<String, Account> getAccounts() {
        return accounts;
    }

    // Get All Transactions
    public ArrayList<Transaction> getTransactions() {
        return transactions;
    }

    // Search Account
    public Account searchAccount(String accountNumber) {

        return accounts.get(accountNumber);

    }

    // Delete Account
    public void deleteAccount(String accountNumber) {

        if (accounts.containsKey(accountNumber)) {

            accounts.remove(accountNumber);

            System.out.println("Account Deleted Successfully.");

        } else {

            System.out.println("Account Not Found.");

        }

    }

}