public class constructor_with_param_atuddent {
    int reg_no;
    String name;
    String stream;

    //constructor.
    constructor_with_param_atuddent(int reg, String name1, String stream1)
    {
        reg_no = reg;
        name= name1;
        stream=stream1;
        System.out.println("In the constructor with the arguments of the students.. and the data is " + reg_no + name + stream);

    }
    public void fn(){
        System.out.println("Inside fn" + this.name);
    }

    public static void fn1(){
        System.out.println("Inside fn1");
    }
    public static void main(String args[])

    {
        constructor_with_param_atuddent student_1 = new constructor_with_param_atuddent(10, " Rohit","CS");
        constructor_with_param_atuddent student_2 = new constructor_with_param_atuddent(1, " amulya ", "ECE");
        student_1.fn();
        student_2.fn();
        fn1();
    }
}


