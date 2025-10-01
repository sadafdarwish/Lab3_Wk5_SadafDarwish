import java.util.Scanner;

public class DriverMainClass_SadafDarwish {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // Loop for 3 accounts
        for (int i = 1; i <= 3; i++) {
            System.out.println("\n--- Create Account " + i + " ---");
            System.out.print("Enter account number: ");
            String accNo = sc.nextLine();
            System.out.print("Enter opening balance (must be >= 50): ");
            double openingBalance = sc.nextDouble();
            sc.nextLine(); // consume leftover newline

            SavingsAccount_SD account = new SavingsAccount_SD(accNo, openingBalance);
            System.out.println("Created: " + account);

            // Run 1: Deposit $1000
            System.out.println("\nRun 1: Deposit $1000");
            account.deposit(1000);
            System.out.println("Balance after deposit: $" + account.getBalance());

            // Run 2: Withdraw $600
            System.out.println("\nRun 2: Withdraw $600");
            boolean success = account.withdraw(600);
            if (success) {
                System.out.println("Balance after withdrawal: $" + account.getBalance());
            } else {
                System.out.println("Withdrawal denied (insufficient funds or balance would drop below $50).");
            }

            // Run 3: Withdraw $2500
            System.out.println("\nRun 3: Withdraw $2500");
            success = account.withdraw(2500);
            if (success) {
                System.out.println("Balance after withdrawal: $" + account.getBalance());
            } else {
                System.out.println("Withdrawal denied (insufficient funds or balance would drop below $50).");
            }

            System.out.println("-----------------------------------");
        }

        sc.close();
    }
}

