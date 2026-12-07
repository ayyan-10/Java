import java.util.*;
public class thirdSmallest {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter the number of elements in the array (up to 10):");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        Arrays.sort(arr);
        System.out.println("Third smallest element: " + arr[2]);    
    }
}
