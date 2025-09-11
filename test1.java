
class A{
    int i;
    String name;
    public int jj = 10;
    private int kk = 20;
    protected int tt = 30;

    static int xx = 5550;
    A(){
        System.out.println("Inside A's cond");
    }
    A(int i){
        this.i = i;
        System.out.println("AAAA");
    }
    A(String name){
        this.name = name;
        System.out.println("BBBB");

    }

    public void fn(){
        System.out.println("Inside fn");
    }
    public void fn2(A a){
        System.out.println("Inside fn2" + a.jj);
    }
    public void setXX(int i){
        this.xx = i;
    }
    public int getXX(){
        return this.xx;
    }
}


public class test1{
    test1(){
        System.out.println("Inside constructor");
    }
    public static void main(String args[]){
        System.out.println("Hii!! Team");

        A a = new A();
        a.fn();
        a.fn2(a);
        A a1 = new A(10);
        A a2 = new A("Amulya H S");
        // a1.fn();
        // a2.fn();
        System.out.println(a.jj);  //public
        System.out.println(a.tt);   //protected
       // System.out.println(a.kk);  //private
    System.out.println("Before setting the Value of XX, a1"  + a1.getXX());
       System.out.println("Before setting the Value of XX, a2 "  + a2.getXX());
       a.setXX(100);
       System.out.println("Value of XX after setting "  + a1.getXX());
    System.out.println("after setting the Value of XX, a2"  + a2.getXX());
    }


}