import java.util.*;
public class Spiral {
    public static void main(String[] args) {
        int n,m;
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Row:");
        n=sc.nextInt();
        System.out.println("Enter Column:");
        m=sc.nextInt();
        int[][] a=new int[n][m];
        System.out.println("Enter array element:");
        for(int i=0;i<m;i++){
            for(int j=0;j<m;j++){
                a[i][j]=sc.nextInt();
            }
        }
        int top=0,bottom=n-1,left=0,right=m-1;
        while(top<=bottom && left<=right){
            for(int i=left;i<=right;i++){
                System.out.print(a[top][i]);
            }
            top++;
            for(int i=top;i<=bottom;i++){
                System.out.print(a[i][right]);
            }
            right--;
            if(top<=bottom){
                for(int i=right;i>=left;i--){
                    System.out.print(a[bottom][i]);
                }
                bottom--;
            }
            if(left<=right){
                for(int i=bottom;i>=top;i--){
                    System.out.print(a[i][left]);
                }
                left++;
            }
        }
}
}