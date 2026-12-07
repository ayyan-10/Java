import java.util.Scanner;
public class SeriesSum {
    double x;
    int n;
    SeriesSum(double x, int n) {
        this.x = x;
        this.n = n;
        double sum = 0.0;
        System.out.print("Series: ");
        for (int i = 0; i <= n; i++) {
            if (i == 0) {
                System.out.print("1");
            } else if (i == 1) {
                System.out.print(" + 1/" + x);
            } else {
                System.out.print(" + 1/" + x + "^" + i);
            }
            sum += 1.0 / Math.pow(x, i);
        }
        System.out.println("\nSum of the series: " + sum);
    }
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the value of x: ");
        double x = sc.nextDouble();
        System.out.print("Enter the value of n: ");
        int n = sc.nextInt();
        SeriesSum obj = new SeriesSum(x, n);
        sc.close();
    }
}
