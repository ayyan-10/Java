import java.util.Scanner;
public class bintooctal {
    public static void main(String[] args) {
        int b1,b2,carry=0,sum=0,i,temp1,temp2,arr[]=new int[20],oct[]=new int[20],k=0,j,num1,num2,num3;
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter the first binary number: ");
         b1 = sc.nextInt();
        System.out.print("Enter the second binary number: ");
         b2 = sc.nextInt();
        temp1=b1;
        temp2=b2;
        for(i=0;temp1!=0||temp2!=0;i++)
        {
            sum=(temp1%10)+(temp2%10)+carry;
            if(sum==0 || sum==1){
                carry=0;
                arr[i]=sum;
            }
            else if(sum==2){
                carry=1;
                arr[i]=0;
            }
            else if(sum==3){
                carry=1;
                arr[i]=1;
            }
            temp1=temp1/10;
            temp2=temp2/10;
        }
        if(carry==1){
            arr[i]=1;
            i++;
        }
       for (j=0;j<i;j=j+3){
        num1=arr[j];
        num2=arr[j+1];
        num3=arr[j+2];
        oct[k++]=num1+(num2*2)+(num3*4);
       }
       System.out.print("The sum of two binary numbers in octal is: ");
       for(j=k-1;j>=0;j--){
        System.out.print(oct[j]);
        }
        sc.close();
    }
}
