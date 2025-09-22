import java.util.InputMismatchException;
import java.util.Scanner;

class InsufficientBalanceException extends Exception {
    public InsufficientBalanceException(String message) {
        super(message);
    }
}

public class Question_1 {
    private double balance;

    public Question_1(double balance) {
        this.balance = balance;
    }

    public void withdraw(double amount) throws InsufficientBalanceException {
        if (amount > balance) {
            throw new InsufficientBalanceException("Withdrawal failed: Insufficient balance.");
        }
        balance -= amount;
        System.out.println("Withdrawal successful. Remaining balance: " + balance);
    }

    public double calculateInterest(double rate) {
        return balance / rate;
    }

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        double balance = 0, withdrawAmount = 0, interestRate = 0;
        boolean validInput = false;

        while (!validInput) {
            try {
                System.out.print("Enter account balance: ");
                balance = scanner.nextDouble();
                if (balance < 0) throw new InputMismatchException();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid positive number for balance.");
                scanner.nextLine();
            }
        }

        Question_1 account = new Question_1(balance);

        validInput = false;
        while (!validInput) {
            try {
                System.out.print("Enter withdrawal amount: ");
                withdrawAmount = scanner.nextDouble();
                if (withdrawAmount < 0) throw new InputMismatchException();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid positive number for withdrawal amount.");
                scanner.nextLine();
            }
        }

        try {
            account.withdraw(withdrawAmount);
        } catch (InsufficientBalanceException e) {
            System.out.println(e.getMessage());
        }

        validInput = false;
        while (!validInput) {
            try {
                System.out.print("Enter interest rate (non-zero): ");
                interestRate = scanner.nextDouble();
                if (interestRate == 0) throw new ArithmeticException();
                validInput = true;
            } catch (InputMismatchException e) {
                System.out.println("Invalid input. Please enter a valid number for interest rate.");
                scanner.nextLine();
            } catch (ArithmeticException e) {
                System.out.println("Interest rate cannot be zero. Please enter a non-zero value.");
            }
        }

        try {
            double interest = account.calculateInterest(interestRate);
            System.out.println("Calculated interest: " + interest);
        } catch (ArithmeticException e) {
            System.out.println("Error in interest calculation: " + e.getMessage());
        }

        System.out.println("Banking operations completed.");
        scanner.close();
    }
}

// Output Example:
// Enter account balance: 1000
// Enter withdrawal amount: 500
// Withdrawal successful. Remaining balance: 500.0
// Enter interest rate (non-zero): 5
// Calculated interest: 100.0