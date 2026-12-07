import java.util.Scanner;
public class Shift {
    public static void main(String[] args) {
        int n, i;
        int[] arr = new int[10];
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array (up to 10):");
        n = sc.nextInt();
        System.out.println("Enter " + n + " array elements:");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Enter r:");
        int r = sc.nextInt();
        for (i = 0; i<n;i++)
            System.out.println(arr[i]);
        for (i = 0; i<r;i++){
            System.out.println(arr[i]);
        }
    }
}
