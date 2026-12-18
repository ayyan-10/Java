class saving
{
  static int rate=6;
  int acc;
  float balance;
  double interest;

  saving(int acc, float balance) {
    this.balance=balance;
    this.acc=acc;
    }

  public void display()
  {
    interest=balance*(rate/100.0);
    System.out.println(interest);
  }
}

class Bank{
  public static void main(String[] args) {
      saving obj1= new saving (121,300);
      obj1.display();
  }
}