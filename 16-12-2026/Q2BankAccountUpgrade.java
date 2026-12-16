public class Q2BankAccountUpgrade {
    static class BankAccount {
        String accountNumber, holderName; double balance;
        BankAccount(String accountNumber, String holderName, double balance) {
            this.accountNumber = accountNumber; this.holderName = holderName; this.balance = balance;
        }
        BankAccount(BankAccount other) { this(other.accountNumber, other.holderName, other.balance); }
        boolean withdraw(double amount) {
            if (amount <= 0 || amount > balance) return false;
            balance -= amount; return true;
        }
    }
    static class SavingsAccount extends BankAccount {
        double interestRate, minimumBalance;
        SavingsAccount(BankAccount source, double interestRate, double minimumBalance) {
            super(source);
            if (minimumBalance < 0 || balance < minimumBalance) throw new IllegalArgumentException("Invalid minimum balance");
            this.interestRate = interestRate; this.minimumBalance = minimumBalance;
        }
        @Override boolean withdraw(double amount) {
            if (amount <= 0 || balance - amount < minimumBalance) return false;
            return super.withdraw(amount);
        }
        void creditInterest() { balance += balance * interestRate / 100; }
    }
    public static void main(String[] args) {
        BankAccount original = new BankAccount("A100", "Meera", 1000);
        SavingsAccount savings = new SavingsAccount(original, 5, 500);
        System.out.printf("Copied: %s, %s, %.2f%n", savings.accountNumber, savings.holderName, savings.balance);
        System.out.println("Withdraw 300: " + savings.withdraw(300));
        System.out.println("Withdraw 300 again: " + savings.withdraw(300));
        savings.creditInterest();
        System.out.printf("Balance after interest: %.2f; original: %.2f%n", savings.balance, original.balance);
    }
}
