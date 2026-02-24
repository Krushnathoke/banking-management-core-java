import java.util.ArrayList;
import java.util.List;

public class BankService {

    private List<BankAccount> accounts = new ArrayList<>();

    public void createAccount(int accNo, String name, double balance) {
        BankAccount account = new BankAccount(accNo, name, balance);
        accounts.add(account);
        System.out.println("✅ Account created successfully!");
    }

    public BankAccount findAccount(int accNo) {
        for (BankAccount acc : accounts) {
            if (acc.getAccountNumber() == accNo) {
                return acc;
            }
        }
        return null;
    }

    public void deposit(int accNo, double amount) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            acc.deposit(amount);
            System.out.println("✅ Amount deposited successfully");
        } else {
            System.out.println("❌ Account not found");
        }
    }

    public void withdraw(int accNo, double amount) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            if (acc.withdraw(amount)) {
                System.out.println("✅ Withdrawal successful");
            } else {
                System.out.println("❌ Insufficient balance");
            }
        } else {
            System.out.println("❌ Account not found");
        }
    }

    public void checkBalance(int accNo) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            System.out.println("💰 Current Balance: " + acc.getBalance());
        } else {
            System.out.println("❌ Account not found");
        }
    }

    public void showTransactions(int accNo) {
        BankAccount acc = findAccount(accNo);
        if (acc != null) {
            System.out.println("📄 Transaction History:");
            for (String t : acc.getTransactionHistory()) {
                System.out.println("- " + t);
            }
        } else {
            System.out.println("❌ Account not found");
        }
    }
}