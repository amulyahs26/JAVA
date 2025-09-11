package exception;

public class Test3 {
    public static void main(String args[]){

    int a = 10;
    int b = 0;
    try{
        System.out.println("Message" + div(a,b));


    } catch(Exception e){
        System.out.println("Inside Exception");
    }
}
    private static int div(int a , int b) throws Exception{
        if(b == 0){
            throw new Exception("Second argument is zero, division by zero not allowed");
        }
        return a/b;
    }
}
