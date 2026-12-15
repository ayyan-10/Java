public class simple {
    int b = 20;             
    public int c = 30;      
    public static void main(String[] args) {
        sim obj1 = new sim();
        obj1.showDefault();
        obj1.showPublic();
    }
}
 class sim{
    private int a = 10;
    simple obj2 = new simple();
    private void showPrivate()
    {
        System.out.println("Private a: " + a);
    }
    void showDefault() 
    {
        System.out.println("Default b: " +obj2.b);
    }
    public void showPublic() 
    {
        System.out.println("Public c: " +obj2.c);
         showPrivate();
        
    }
}