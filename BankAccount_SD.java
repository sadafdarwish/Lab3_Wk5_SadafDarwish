public class BankAccount_SD {
    private final String accountNumber;   // must be set once
    protected double balance;

    // Constructor with validation
    public BankAccount_SD(String accountNumber, double openingBalance) {
        if (accountNumber == null || accountNumber.isBlank()) {
            throw new IllegalArgumentException("Account number cannot be empty.");
        }
        if (openingBalance < 0) {
            throw new IllegalArgumentException("Opening balance cannot be negative.");
        }
        this.accountNumber = accountNumber.trim();
        this.balance = openingBalance;
    }

    public String getAccountNumber() {
        return accountNumber;
    }

    public double getBalance() {
        return balance;
    }

    // Deposit method
    public void deposit(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Deposit must be greater than 0");
        }
        balance += amount;
    }

    // Withdraw method (base class version)
    public boolean withdraw(double amount) {
        if (amount <= 0) {
            throw new IllegalArgumentException("Withdrawal must be greater than 0");
        }
        if (amount > balance) {
            return false; // not enough funds
        }
        balance -= amount;
        return true;
    }

    @Override
    public String toString() {
        return "Account #" + accountNumber + " | Balance: $" + String.format("%.2f", balance);
    }
}
