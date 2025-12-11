package ThreadDemo;

public class D  implements Runnable{
    @Override
    public void run(){
        System.out.println("This code is running in thread "+Thread.currentThread());
    }
    public static void main(String[] args) {
        System.out.println("Hello world From "+Thread.currentThread());
       D obj=new D();
       Thread t1=new Thread(obj,"MyworkerThread");
      t1.start();
      System.out.println(t1.getName());

    }
    }
    
