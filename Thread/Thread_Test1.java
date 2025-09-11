//package Harman1;

class MyThread extends Thread{
    public void run(){
        for(int i = 1; i<= 5 ; i++){
            try{
            System.out.println("Before Sleep");
            Thread.sleep(100);
            System.out.println("after sleep");
        }   catch(Exception e){
            System.out.println("Inside Exception" + e);
        }
            System.out.println("Thread" + Thread.currentThread().getId() + "i=" + i);
        }
    }
}
public class Thread_Test1 {
    public static void main(String args[]){
        MyThread t1 = new MyThread();
        MyThread t2 = new MyThread();
        MyThread t3 = new MyThread();

        // t3.setPriority(Thread.MAX_PRIORITY);
        // t2.setPriority(Thread.MIN_PRIORITY);
        // t1.setPriority(Thread.NORM_PRIORITY);

        t1.start();
        t2.start();
        t3.start();

        try{
            t1.join();
            // t2.join();
            // t3.join();
        } catch(Exception e){
            System.out.println("Inside exception" + e);
        }
    System.out.println("111");
    System.out.println("2222");
    System.out.println("At the end of the main thread");
    }
    
}
