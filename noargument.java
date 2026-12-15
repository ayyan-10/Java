import java.util.Scanner;
public class noargument {
    int x=2,n,a=0,sum=1;
    Scanner sc = new Scanner(System.in);
     public noargument() {
          n = sc.nextInt();
          for(int i=0;i<n;i++){
              sum=sum*x;
                 System.out.print(sum+",");

          }
    }
    
   
    public static void main(String[] args) {
        new noargument();
    }

}
