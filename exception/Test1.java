package exception;
public class Test1 {
    public static void main(String[] args) {
    try{
        int a[] = new int[2];
        try{
        int b = 0 ;
        int c = 10;
        int d = c/b;
        } catch(Exception e){
            System.out.println("Inside Exception" + e);
        }
        
        System.out.println("Value" + a[3]);
    System.out.println("1111");
}catch(ArrayIndexOutOfBoundsException e){
    System.out.println("Inside the catch "+ e);
}   catch(Exception e){
        System.out.println("inside  Exception " + e);
} finally{
    System.out.println("Inside finally");
}
    System.out.println("After the exception");
}

}
    

