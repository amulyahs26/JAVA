//final class connot be inhertited if we try to inhertite from this it will shows error
class A{
        int a1 = 20;
        public int a2 = 299;
        protected int a3 = 500;
        private int a4 = 600;

    public void fn3(int i){
        System.out.println("Inside fn3" + i);
    }

    public void fn3(int i , int j){
        System.out.println("Inside fn3" + i + "j=" + j);
    }
    public int getVal(){
        return this.a4;
    }
}
class B extends A{
    int i = 20;
    public void fn2(){
        System.out.println("Inside fn2 " + this.a1);
        System.out.println("Inside fn2 " + this.a2);
        System.out.println("Inside fn2 " + this.a3);
        System.out.println("Inside fn2" + this.getVal());
        super.fn3();
        fn3(20);
        fn3(200,400);

    }
}
public class Test2 extends B{
    public void fn(){
        System.out.println("Inside fn");
        //super.fn();
    }
    public static void main(String args []){
        System.out.println("Inside main method");
        
        B b = new B();
        b.fn2();
    }

    //t.fn();
}