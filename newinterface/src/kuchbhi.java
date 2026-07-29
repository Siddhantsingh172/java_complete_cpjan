abstract class kuchb {
    abstract void fun();
    void fun2()
    {
        System.out.println("fun2");
    }
}

class kuch extends kuchb {
    void fun() {
        System.out.println("Hello World");
    }

}
public class kuchbhi{
    public static void main(String[] args) {
        kuch b = new kuch();
        b.fun();
        b.fun2();

    }
}

