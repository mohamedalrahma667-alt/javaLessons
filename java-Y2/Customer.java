
public class Customer {

    // Attributes
    private String name;
    private String pin;
    private BankAccont account;

    // Constructor
    public Customer(String name, String pin, BankAccont account) {

        this.name = name;
        this.pin = pin;
        this.account = account;
    }

    // Check PIN
    public boolean checkPIN(String enteredPIN) {

        return pin.equals(enteredPIN);
    }

    // Get Customer Name
    public String getName() {
        return name;
    }

    // Get Bank Account
    public BankAccont getAccount() {
        return account;
    }
}
