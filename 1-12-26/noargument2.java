import java.util.Scanner;
public class noargument2 {
    float x=2,a=0,sum=0;
    float temp=0;
    noargument2(int n) {
        sum++;
        for(int i=0;i<n;i++){
             System.out.print("1/"+sum+",");
            sum=sum*x;
            temp=temp+(1/sum);
           
        }
        System.out.println("The sum of the series is: "+temp);
    }   
    public static void main(String[] args) {
        int n;
         Scanner sc = new Scanner(System.in);
           n = sc.nextInt();
        new noargument2(n);
    }

}
