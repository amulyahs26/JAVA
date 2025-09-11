abstract class A{
   abstract void fn();
}
public class Test3 extends A{
    public static void main(String args []){

        A a = new Test3();
        a.fn();

    }
    void fn(){
        System.out.println("Inside fn");
    }
}
