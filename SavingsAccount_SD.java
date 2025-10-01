public class SavingsAccount_SD extends BankAccount_SD {
    private static final double MIN_BALANCE = 50.0; // must stay at least $50

    // Constructor calls parent constructor using super
    public SavingsAccount_SD(String accountNumber, double openingBalance) {
        super(accountNumber, openingBalance);
        if (openingBalance < MIN_BALANCE) {
            throw new IllegalArgumentException(
                "Opening balance must be at least $" + MIN_BALANCE + " for a Savings Account."
            );
        }
    }

    // Override withdraw() method
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be greater than 0");
        }
        // Ensure balance never drops below $50
        if (amount > getBalance() || (getBalance() - amount) < MIN_BALANCE) {
            return false; // not allowed
        }
        balance -= amount;
        return true;
    }
}
