import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        // Initialize a bank account with a starting balance of $1000
        BankAccount myAccount = new BankAccount(1000.00);
        
        // Connect the account to the ATM
        ATM atmMachine = new ATM(myAccount);
        
        Scanner scanner = new Scanner(System.in);
        boolean isRunning = true;

        System.out.println("=================================");
        System.out.println("   Welcome to the Secure ATM     ");
        System.out.println("=================================");

        while (isRunning) {
            System.out.println("\nPlease select an option:");
            System.out.println("1. Check Balance");
            System.out.println("2. Deposit Funds");
            System.out.println("3. Withdraw Funds");
            System.out.println("4. Exit");
            System.out.print("Your choice: ");

            try {
                int choice = scanner.nextInt();

                switch (choice) {
                    case 1:
                        atmMachine.checkBalance();
                        break;
                    case 2:
                        System.out.print("Enter amount to deposit: $");
                        double depositAmount = scanner.nextDouble();
                        atmMachine.deposit(depositAmount);
                        break;
                    case 3:
                        System.out.print("Enter amount to withdraw: $");
                        double withdrawAmount = scanner.nextDouble();
                        atmMachine.withdraw(withdrawAmount);
                        break;
                    case 4:
                        System.out.println("\nThank you for using the Secure ATM. Goodbye!");
                        isRunning = false;
                        break;
                    default:
                        System.out.println("\n[ERROR] Invalid option. Please select a number between 1 and 4.");
                }
            } catch (InputMismatchException e) {
                System.out.println("\n[ERROR] Invalid input. Please enter valid numbers only.");
                scanner.next(); // Clear the bad input from the scanner buffer
            }
        }
        scanner.close();
    }
}