import java.util.HashMap;

public class Admin {

    private final String adminUsername = "admin";
    private final String adminPassword = "1234";

    // Admin Login
    public boolean login(String username, String password) {

        return adminUsername.equals(username) &&
               adminPassword.equals(password);

    }

    // View All Accounts
    public void viewAllAccounts(HashMap<String, Account> accounts) {

        if (accounts.isEmpty()) {

            System.out.println("\nNo Accounts Found.");
            return;

        }

        System.out.println("\n========== All Accounts ==========");

        for (Account account : accounts.values()) {

            account.displayAccount();

        }

    }

    // Search Account
    public void searchAccount(HashMap<String, Account> accounts, String accountNumber) {

        Account account = accounts.get(accountNumber);

        if (account == null) {

            System.out.println("Account Not Found.");

        } else {

            account.displayAccount();

        }

    }

    // Delete Account
    public void deleteAccount(HashMap<String, Account> accounts, String accountNumber) {

        if (accounts.remove(accountNumber) != null) {

            System.out.println("Account Deleted Successfully.");

        } else {

            System.out.println("Account Not Found.");

        }

    }

    // Total Bank Balance
    public void totalBankBalance(HashMap<String, Account> accounts) {

        double total = 0;

        for (Account account : accounts.values()) {

            total += account.getBalance();

        }

        System.out.println("Total Bank Balance : ₹" + total);

    }

}