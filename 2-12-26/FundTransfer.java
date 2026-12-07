import java.util.Scanner;
public class FundTransfer {
    Transfer(long accountNumber, double amount) {
        System.out.println("Transferring " + amount + " from account number: " + accountNumber);
    }
    Transfer(String upiId, double amount) {
        if(amount > 100000) {
            System.out.println("Amount exceeds the limit for UPI transfer.");
        }
        else{
            System.out.println("Transferring " + amount + " from UPI ID: " + upiId);
        }
    }
    Transfer(long accountNumber, double amount, boolean isImmediate) {
        if (isImmediate) {
            amount -= 5 + (amount * (18/100));
            System.out.println("Transferring " + amount + " immediately from account number: " + accountNumber);
        }
        else {
            Transfer(accountNumber, amount);
        }
    }
    Transfer(String mobileNumber, int amount) {
        System.out.println("Transferring " + amount + " from mobile number: " + mobileNumber);
    }
    public class Main {
        public static void main(String[] args) {
            Scanner sc = new Scanner(System.in);
            System.out.println("Enter the transfer method (1 for account number, 2 for UPI ID, 3 for mobile number): ");
            int method = sc.nextInt();
            Transfer transfer = new Transfer(0, 0);
            switch (method) {
                case 1:
                    System.out.println("Enter account number: ");
                    long accountNumber = sc.nextLong();
                    System.out.println("Enter amount: ");
                    double amount = sc.nextDouble();
                    System.out.println("Do you want to transfer immediately? (true/false): ");
                    boolean isImmediate = sc.nextBoolean();
                    new Transfer(accountNumber, amount, isImmediate);
                    break;
                case 2:
                    System.out.println("Enter UPI ID: ");
                    String upiId = sc.next();
                    System.out.println("Enter amount: ");
                    double upiAmount = sc.nextDouble();
                    new Transfer(upiId, upiAmount);
                    break;
                case 3:
                    System.out.println("Enter mobile number: ");
                    String mobileNumber = sc.next();
                    System.out.println("Enter amount: ");
                    int mobileAmount = sc.nextInt();
                    new Transfer(mobileNumber, mobileAmount);
                    break;
                default:
                    System.out.println("Invalid transfer method.");
            }
        }
    }
}
