import java.util.*;
public class Mountain {
    public static void main(String[] args) {
        int count=0;
        char c;
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the value:");
        String s=sc.nextLine();
        for(int i=0;i<s.length();i++){
            c=s.charAt(i);
        if(c=='u' || c=='U'){
                count++;
        }
        else if(c=='d' || c=='D'){
                count--;
        }
        else{
            System.out.println("Enter correct Element.");
        }
    }
    System.out.println(count);
    sc.close();
    }
}
