package animals;

public class Mammal implements Animal{
    public void eat(){
        System.out.println("Inside the eat");

    }
    public void travel(){

        System.out.println("Inside the travel");
    }
    public void test(){
        System.err.println("Inside test");
    }
    public static void main(String args[]){
        Mammal m = new Mammal();
        m.eat();
        m.travel();
        m.test();

    }
}
    

