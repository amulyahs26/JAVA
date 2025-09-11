class Over_Demo{
    private int num = 50;

    public static class Inner_demo{
        public static void getNum(){
            System.out.println("Inside Inner class");
            //return num;
        }
    }
}

public class innerclass2 {
    public static void main(String args[]){
        //Over_Demo outer = new Over_Demo();
        Over_Demo.Inner_demo.getNum();
       // System.out.println(inner.getNum());

    }
    
}
