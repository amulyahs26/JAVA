public class CallByreference {
    int data = 20;
    public void  functionDemo (CallByreference test){
        test.data = test.data * 2;
    }
    public static void main(String[] args) {
        CallByreference c1 = new CallByreference();
        System.out.println("Before calling the function: " + c1.data);
        c1.functionDemo (c1);
        System.out.println("After calling the function: " + c1.data);
    }
    
}
