import java.util.Scanner;

public class Main {

    private static final Scanner scanner = new Scanner(System.in);

    public static void main(String[] args) {
        Bank bank = new Bank();
        Admin admin = new Admin();

        System.out.println("Welcome to Banking Management System");

        while (true) {
            System.out.println("\n===== Main Menu =====");
            System.out.println("1. Create Account");
            System.out.println("2. Customer Login");
            System.out.println("3. Admin Login");
            System.out.println("4. Exit");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> createAccount(bank);
                case "2" -> customerLogin(bank);
                case "3" -> adminLogin(bank, admin);
                case "4" -> {
                    System.out.println("Thank you for using Banking Management System.");
                    scanner.close();
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void createAccount(Bank bank) {
        System.out.println("\n=== Create Account ===");
        System.out.print("Name: ");
        String name = scanner.nextLine().trim();

        System.out.print("Age: ");
        int age = readInteger();

        System.out.print("Phone (10 digits): ");
        String phone = scanner.nextLine().trim();

        System.out.print("Address: ");
        String address = scanner.nextLine().trim();

        System.out.print("4-digit PIN: ");
        int pin = readInteger();

        System.out.print("Opening Balance: ");
        double openingBalance = readDouble();

        bank.createAccount(name, age, phone, address, pin, openingBalance);
    }

    private static void customerLogin(Bank bank) {
        System.out.println("\n=== Customer Login ===");
        System.out.print("Account Number: ");
        String accountNumber = scanner.nextLine().trim();

        System.out.print("PIN: ");
        int pin = readInteger();

        Account account = bank.login(accountNumber, pin);

        if (account == null) {
            return;
        }

        while (true) {
            System.out.println("\n--- Customer Menu ---");
            System.out.println("1. Deposit");
            System.out.println("2. Withdraw");
            System.out.println("3. Transfer");
            System.out.println("4. Check Balance");
            System.out.println("5. View Account Details");
            System.out.println("6. Transaction History");
            System.out.println("7. Logout");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> {
                    System.out.print("Amount to deposit: ");
                    double amount = readDouble();
                    bank.deposit(account.getAccountNumber(), amount);
                }
                case "2" -> {
                    System.out.print("Amount to withdraw: ");
                    double amount = readDouble();
                    bank.withdraw(account.getAccountNumber(), amount);
                }
                case "3" -> {
                    System.out.print("Receiver Account Number: ");
                    String receiver = scanner.nextLine().trim();
                    System.out.print("Amount to transfer: ");
                    double amount = readDouble();
                    bank.transfer(account.getAccountNumber(), receiver, amount);
                }
                case "4" -> bank.checkBalance(account.getAccountNumber());
                case "5" -> bank.viewAccount(account.getAccountNumber());
                case "6" -> bank.transactionHistory(account.getAccountNumber());
                case "7" -> {
                    System.out.println("Logged out successfully.");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static void adminLogin(Bank bank, Admin admin) {
        System.out.println("\n=== Admin Login ===");
        System.out.print("Username: ");
        String username = scanner.nextLine().trim();

        System.out.print("Password: ");
        String password = scanner.nextLine().trim();

        if (!admin.login(username, password)) {
            System.out.println("Invalid admin credentials.");
            return;
        }

        System.out.println("Admin login successful.");

        while (true) {
            System.out.println("\n--- Admin Menu ---");
            System.out.println("1. View All Accounts");
            System.out.println("2. Search Account");
            System.out.println("3. Delete Account");
            System.out.println("4. Total Bank Balance");
            System.out.println("5. Logout");
            System.out.print("Select an option: ");

            String choice = scanner.nextLine().trim();

            switch (choice) {
                case "1" -> admin.viewAllAccounts(bank.getAccounts());
                case "2" -> {
                    System.out.print("Account Number: ");
                    String accountNumber = scanner.nextLine().trim();
                    admin.searchAccount(bank.getAccounts(), accountNumber);
                }
                case "3" -> {
                    System.out.print("Account Number: ");
                    String accountNumber = scanner.nextLine().trim();
                    admin.deleteAccount(bank.getAccounts(), accountNumber);
                }
                case "4" -> admin.totalBankBalance(bank.getAccounts());
                case "5" -> {
                    System.out.println("Admin logged out.");
                    return;
                }
                default -> System.out.println("Invalid option. Please try again.");
            }
        }
    }

    private static int readInteger() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Integer.parseInt(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a valid number: ");
            }
        }
    }

    private static double readDouble() {
        while (true) {
            String input = scanner.nextLine().trim();
            try {
                return Double.parseDouble(input);
            } catch (NumberFormatException e) {
                System.out.print("Invalid input. Enter a valid amount: ");
            }
        }
    }
}