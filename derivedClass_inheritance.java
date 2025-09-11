class baseClass1{
    int x= 220;
    baseClass1(){
        System.out.println("In the base class...");
    }
    public void displayX(){System.out.println("Value of x: "+x);}

    public void fn() {System.out.println("Not overridden");}
}

class derivedClass_inheritance2 extends baseClass1 {
    derivedClass_inheritance2() {System.out.println("In the derived class ..");}
    public void displayX() {System.out.println("Inside child class 2..");}

}
public class derivedClass_inheritance extends baseClass1 {
    derivedClass_inheritance() {System.out.println("In the derived class..");}
    public void displayX() {System.out.println("Inside child class 1..");}

    public static void main(String args[]){
        baseClass1 d1 = new derivedClass_inheritance();
        d1.displayX();

        baseClass1 d2 = new derivedClass_inheritance2();
        d2.displayX();

        d1.fn();
        d2.fn();

    }
    
}
