public class Account {

    private String accountNumber;
    private Customer customer;
    private double balance;
    private int pin;

    // Constructor
    public Account(String accountNumber, Customer customer, double balance, int pin) {
        this.accountNumber = accountNumber;
        this.customer = customer;
        this.balance = balance;
        this.pin = pin;
    }

    // Getters
    public String getAccountNumber() {
        return accountNumber;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getBalance() {
        return balance;
    }

    public int getPin() {
        return pin;
    }

    // Setters
    public void setBalance(double balance) {
        this.balance = balance;
    }

    public void setPin(int pin) {
        this.pin = pin;
    }

    // Deposit Money
    public void deposit(double amount) {
        balance += amount;
        System.out.println("₹" + amount + " deposited successfully.");
    }

    // Withdraw Money
    public boolean withdraw(double amount) {

        if (amount > balance) {
            System.out.println("Insufficient Balance!");
            return false;
        }

        balance -= amount;
        System.out.println("₹" + amount + " withdrawn successfully.");
        return true;
    }

    // Display Account Details
    public void displayAccount() {

        System.out.println("\n========== Account Details ==========");
        System.out.println("Account Number : " + accountNumber);
        System.out.println("Customer ID    : " + customer.getCustomerId());
        System.out.println("Name           : " + customer.getName());
        System.out.println("Balance        : ₹" + balance);
        System.out.println("=====================================");
    }
}