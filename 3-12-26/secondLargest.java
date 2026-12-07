import java.util.*;
public class secondLargest {
    public static void main(String[] args) {
        int l=0, sl=0;
        Scanner sc = new Scanner(System.in);
        int[] arr = new int[10];
        System.out.println("Enter the number of elements in the array (up to 10):");
        int n = sc.nextInt();
        System.out.println("Enter " + n + " array elements:");
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (int i = 0; i < n; i++) {
            if (arr[i]>l){
                sl=l;
                l=arr[i];
                }
            if (arr[i]>sl && arr[i]<l){
                sl=arr[i];
            }
        }
        System.out.println("Second largest element: " + sl);
    sc.close();
    }
}
