import java.util.*;
public class Socks {
    public static void main(String[] args) {
        int n, i;
        int[] arr = new int[10];
        int f=0;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the number of elements in the array (up to 10):");
        n = sc.nextInt();
        System.out.println("Enter " + n + " array elements:");
        for (i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }
        for (i = 0; i < n; i++) {
            int count=1;
            for(int j=i+1;j<n;j++){
                if(arr[i]==arr[j] && arr[i]>=0){
                    count++;
                    arr[j] = -1;
                }
            }
            f+=count/2;
        }
        System.out.println(f);
}
}