public class prog2 {
    public static void main(String[] args) {
        SavingsAccount original = new SavingsAccount("SA1001", "Anand", 1000.0, 5.0, 500.0);
        SavingsAccount copy = new SavingsAccount(original);
        System.out.println("Savings account copied from the original:");
        copy.displayDetails();
        copy.withdraw(300.0); 
        copy.withdraw(250.0); 
        copy.creditInterest();
        System.out.println("\nCopied account after transactions:");
        copy.displayDetails();
        System.out.println("\nOriginal account remains unchanged:");
        original.displayDetails();
    }
}
class BankAccount {
    private final String accountNumber;
    private final String holderName;
    protected double balance;
    public BankAccount(String accountNumber, String holderName, double balance) {
        if (balance < 0) {
            throw new IllegalArgumentException("Starting balance cannot be negative.");
        }
        this.accountNumber = accountNumber;
        this.holderName = holderName;
        this.balance = balance;
    }
    public BankAccount(BankAccount other) {
        this(other.accountNumber, other.holderName, other.balance);
    }
    public boolean withdraw(double amount) {
        if (amount <= 0 || amount > balance) {
            System.out.println("Withdrawal rejected: invalid amount or insufficient funds.");
            return false;
        }
        balance -= amount;
        System.out.printf("Withdrawal successful: %.2f%n", amount);
        return true;
    }
    public void displayDetails() {
        System.out.println("Account number: " + accountNumber);
        System.out.println("Holder name: " + holderName);
        System.out.printf("Balance: %.2f%n", balance);
    }
}
class SavingsAccount extends BankAccount {
    private final double interestRate;
    private final double minimumBalance;
    public SavingsAccount(String accountNumber, String holderName, double balance,
                          double interestRate, double minimumBalance) {
        super(accountNumber, holderName, balance);
        if (interestRate < 0 || minimumBalance < 0 || balance < minimumBalance) {
            throw new IllegalArgumentException("Invalid rate or minimum balance.");
        }
        this.interestRate = interestRate;
        this.minimumBalance = minimumBalance;
    }
    public SavingsAccount(SavingsAccount other) {
        super(other);
        this.interestRate = other.interestRate;
        this.minimumBalance = other.minimumBalance;
    }
    @Override
    public boolean withdraw(double amount) {
        if (amount <= 0 || balance - amount < minimumBalance) {
            System.out.println("Withdrawal rejected: minimum balance must be maintained.");
            return false;
        }
        return super.withdraw(amount);
    }
    public void creditInterest() {
        double interest = balance * interestRate / 100.0;
        balance += interest;
        System.out.printf("Interest credited: %.2f%n", interest);
    }
    @Override
    public void displayDetails() {
        super.displayDetails();
        System.out.printf("Interest rate: %.2f%%%n", interestRate);
        System.out.printf("Minimum balance: %.2f%n", minimumBalance);
    }
}