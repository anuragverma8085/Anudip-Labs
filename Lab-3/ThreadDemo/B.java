package ThreadDemo;
public class B extends Thread {
    // public static void main(String[] args) {
        
    
    @Override
    public void run(){
        for(;;){
            System.out.println("World");
        }
    }
    
}
