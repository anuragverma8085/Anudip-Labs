package ThreadDemo;

public class C {
    public static void main(String[] args) {
        B t=new B();
        t.start();
        for(int i=0;i<10;i++)
        {
            System.out.println("Hello");
        }
    }
    
}
