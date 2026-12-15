public class SimpleScope {
    private int a = 10;     // private data member
    int b = 20;             // default data member
    public int c = 30;      // public data member

    private void showPrivate() {
        System.out.println("Private a: " + a);
    }

    void showDefault() {
        System.out.println("Default b: " + b);
    }

    public void showPublic() {
        System.out.println("Public c: " + c);
        showPrivate();
    }

    public static void main(String[] args) {
        SimpleScope obj = new SimpleScope();
        obj.showDefault();
        obj.showPublic();
    }
}