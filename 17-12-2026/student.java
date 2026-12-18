import java.util.*;

class Registration
{
 int id;
 String name;
 static int total;
 Registration(int id,String name){
  this.id=id;
  this.name= name;

  total++;
 }
 public void display()
 {
  System.out.println("id="+id);
  System.out.println("name="+name);
  System.out.println("total"+total);
 }

}

public class student
{
  public static void main(String[] args) {
      Registration obj1= new Registration(1,"a");
      obj1.display();
      Registration obj2= new Registration(2,"al");
      obj2.display();
      Registration obj3= new Registration(3,"alf");
      obj3.display();
      Registration obj4= new Registration(4,"alfin");
      obj4.display();
  }
}