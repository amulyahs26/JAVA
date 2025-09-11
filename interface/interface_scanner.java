import java.util.Scanner;

interface A{
    int add(int a, int b);
    int mul(int a, int b);
}

interface B extends A{
    int div(int a, int b);
    int add(int a, int b, int c);
}

class interface_scanner implements B {
    public int add(int a, int b){
        return (a+b);
    }
    public int mul(int a, int b){
        return (a * b);
    }
    public int div(int a, int b){
        return (a / b);
    }

     public int add(int a, int b, int c){
        System.out.println("Val " + a + " " + b + " " + c);
        int d = a + b + c;
        System.out.println("dc"+d);
        return d;
    }
    public static void main(String args[]){
        System.out.println("Inside main");

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter the two numbers:");
        int x = sc.nextInt();
        int y = sc.nextInt();
        int z = sc.nextInt();
        System.out.println("Val " + x + " " + y + " " + z);

        interface_scanner b = new interface_scanner();
        int result = b.add(x,y);
        System.out.println("Result" + result);

        int result2 = b.mul(x,y);
        System.out.println("Result" + result2);
        int result3 = b.div(x,y);
        System.out.println("Result" + result3);
        int result4 = b.add(x,y,z);
        System.out.println("Result" + result4);
    }

    
}
