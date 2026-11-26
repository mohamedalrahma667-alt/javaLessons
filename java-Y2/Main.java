
import java.util.Scanner;
// class 
public class Main {

    public static void main(String[] args) {

        Scanner input = new Scanner(System.in);

        // Create Bank Account
        BankAccont account = new BankAccont(1000);

        // Create Customer
        Customer customer = new Customer(
            "Mohamed",
            "1234",
            account
        );

        // Authentication
        int attempts = 0;
        boolean loggedIn = false;

        while (attempts < 3) {

            System.out.print("Enter PIN: ");
            String enteredPIN = input.nextLine();

            if (customer.checkPIN(enteredPIN)) {

                loggedIn = true;

                System.out.println("Welcome " + customer.getName());
   
                break;

            } else {

                attempts++;

                System.out.println("Wrong PIN!");

                System.out.println("Attempts left: " + (3 - attempts));
            }
        }
        // class input code run();

        if (loggedIn) {

            int choice;

            do {

                System.out.println("\n===== ATM MENU =====");

                System.out.println("1. Check Balance");
                System.out.println("2. Deposit Money");
                System.out.println("3. Withdraw Money");
                System.out.println("4. Transaction History");
                System.out.println("5. Exit");

                System.out.print("Choose an option: ");

                choice = input.nextInt();

                switch (choice) {

                    case 1:

                        account.checkBalance();

                        break;

                    case 2:

                        System.out.print("Enter amount: ");

                        double depositAmount = input.nextDouble();

                        account.deposit(depositAmount);

                        break;

                    case 3:

                        System.out.print("Enter amount: ");

                        double withdrawAmount = input.nextDouble();

                        account.withdraw(withdrawAmount);

                        break;

                    case 4:

                        account.showTransactions();

                        break;

                    case 5:

                        System.out.println("Thank you for using our ATM!");

                        break;

                    default:

                        System.out.println("Invalid choice!");
                }

            } while (choice != 5);

        } else {

            System.out.println("Your account is locked!");

        }

        input.close();
    }
}
