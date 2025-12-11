 
 package ThreadDemo;
 class A{
  public static void main(String[] args) {
      System.out.println("Hello world");
      System.out.println(Thread.currentThread().getName());
  }
 }
// // extends Thread {
// //   @Override
// //   public void run() {
// //     System.out.println("hello world");

// //     try {
// //         Thread.sleep(2000);
// //     } catch (Exception e) {
// //     }

//   }
//   public static void main(String args[]) throws  Exception {
//     A obj = new A();
//     // A obj1=new A();
//     // obj.start();
//     // obj.join();
//     // System.out.println(obj1.getState());

//     // obj1.start();
//     // System.out.println(obj.getState());
//     // System.out.println(obj1.getState());

    
//     // try {
//     //     Thread.sleep(2000);
//     // } catch (Exception e) {
//     // }
//     obj.interrupt();
//     System.out.println(obj.getState());

//     // for(int i=0;i<10;i++){
//     // System.out.println(" world");
//     // }
  
//   }
// }

// //class World extends Thread {
//  // @Override
//   //public void run() {
//     // for(int i=0;i<10;i++){
//     // System.out.println("hello");
//     // }
//    // System.out.println(Thread.currentThread().getName());
//   //}

// //}
