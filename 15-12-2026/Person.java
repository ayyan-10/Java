import java.util.Scanner;
public class  Person{
   
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter a Name: ");
        String n = sc.nextLine();
        Student obj = new Student();
        obj.display(n);
        sc.close();
    }
    
}
class Student extends Person
{
   public void display(String n){

    System.out.println("Student Name: " + n);
   }
}
