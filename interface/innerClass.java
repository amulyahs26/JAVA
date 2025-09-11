class Over_Demo{
    private int num = 50;

    public class Inner_demo{
        public int getNum(){
            System.out.println("Inside Inner class");
            return num;
        }
    }
}

public class innerClass {
    public static void main(String args[]){
        Over_Demo outer = new Over_Demo();
        Over_Demo.Inner_demo inner = outer.new Inner_demo();
        System.out.println(inner.getNum());

    }
    
}
