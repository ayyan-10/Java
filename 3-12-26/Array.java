import java.util.Scanner;
public class Array {
    public static void main(String[] args) {  
        Scanner sc=new Scanner(System.in); 
        int[] arr = new int[10];
        System.out.println("Enter 5 array elements:");
        for (int i = 0; i < 5; i++) {
            arr[i] = sc.nextInt();
        }
        System.out.println("Array elements:");
        for (int i = 0; i < 5; i++) {
            System.out.println(arr[i]);
        }
    sc.close();
    }
}
