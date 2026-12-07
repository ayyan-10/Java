public class Datatypes {
    int a;
    byte b;
    short s;
    long l;
    float f;
    double d;
    char c;
    boolean bo;
    String str;
    public void print(){
        System.out.println(a);
        System.out.println(b);
        System.out.println(s);
        System.out.println(l);
        System.out.println(f);
        System.out.println(d);
        System.out.println(c);
        System.out.println(bo);
        System.out.println(str);
    }
    public static void main(String[] args){
        Datatypes obj = new Datatypes();
        obj.print();
    }
}