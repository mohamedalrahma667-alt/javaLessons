
public class BankAccont {

    // Attributes
    private double balance;

    // Array to store transactions
    private String[] transactions = new String[100];

    private int transactionCount = 0;

    // Constructor
    public BankAccont(double balance) {
        this.balance = balance;
    }

    // Check Balance
    public void checkBalance() {
        System.out.println("Your Balance: " + balance);
    }

    // Deposit Money
    public void deposit(double amount) {

        if (amount > 0) {

            balance += amount;

            transactions[transactionCount] =
                "Deposited: " + amount;

            transactionCount++;

            System.out.println("Deposit successful!");

        } else {
            System.out.println("Invalid amount!");
        }
    }

    // Withdraw Money
    public void withdraw(double amount) {

        if (amount > 0 && amount <= balance) {

            balance -= amount;

            transactions[transactionCount] =
                "Withdrawn: " + amount;

            transactionCount++;

            System.out.println("Withdrawal successful!");

        } else {
            System.out.println("Insufficient balance or invalid amount!");
        }
    }

    // Show Transaction History
    public void showTransactions() {

        System.out.println("Transaction History:");

        if (transactionCount == 0) {
            System.out.println("No transactions yet.");
        }

        for (int i = 0; i < transactionCount; i++) {
            System.out.println(transactions[i]);
        }
    }
}
