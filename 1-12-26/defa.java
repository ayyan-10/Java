public class defa {
    int a;
    short s;
    double d;
    float f;
    boolean bo;
    char c;
    String st;
    public void print(){
        System.out.println(a);
        System.out.println(s);
        System.out.println(d);
        System.out.println(f);
        System.out.println(bo);
        System.out.println(c);
        System.out.println(st);
    }   
    public static void main(String[] args) {
        defa obj = new defa();
        obj.print();
    }
}