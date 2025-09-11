public class Stack1 {
    final static int MAXSIZE = 8 ;
    public static int stack[] = new int[MAXSIZE];
    public static int top = -1;

    public static int isempty(){
        if(top == -1)
            return 1;
        else
            return 0;
    }

    public static int isfull(){
        if(top == MAXSIZE)
            return 1;
        else
            return 0;
    }
    public static int peek(){
        return stack[top];
    }


    public static void main(String[] args){
        push(44);
        push(10);
        push(62);
        push(123);
        push(15);
        System.out.print("Element at top of the stack: " + peak());
        System.out.println("\nElement");

        while(isempty() != 1){
            int data = pop();
            System.out.println(data + " ");

        }
        boolean res1 = isfull() == 1 ? true : false;
        boolean res2 = isempty() == 1 ? true : false;
        System.out.println("\nStack full: " + res1);
        System.out.println("\nStack empty: " + res2);
    }

}
