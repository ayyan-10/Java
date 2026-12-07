import java.util.Scanner;
public class NoArgCon{
    int n,x,sum=1;
    Scanner sc = new Scanner(System.in);
    public NoArgCon(){
        n = sc.nextInt();
        x = sc.nextInt();
        for(int i=1;i<=x;i++){
            sum = sum*n;
            System.out.println(sum);
        }

    }
    public static void main(String[] s){
        NoArgCon obj = new NoArgCon();
        
    }
}
