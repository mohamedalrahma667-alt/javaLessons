public class BankAccount {

    // Private attribute
    private double balance;

    // Constructor
    public BankAccount(double balance) {
        this.balance = balance;
    }

    // Getter method
    public double getBalance() {
        return balance;
    }

    // Setter method
    public void setBalance(double balance) {

        if (balance >= 0) {
            this.balance = balance;
        } else {
            System.out.println("Invalid balance!");
        }
    }

    public static void main(String[] args) {

        BankAccount account = new BankAccount(1000);

        System.out.println("Initial Balance: " +
                account.getBalance());

        account.setBalance(1500);

        System.out.println("Updated Balance: " +
                account.getBalance());

        account.setBalance(-500);
    }
}