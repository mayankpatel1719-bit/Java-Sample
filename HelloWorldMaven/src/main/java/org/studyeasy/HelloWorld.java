package org.studyeasy;
/* Variable Type
* int
* float
* boolean
* string
* char
* double
* */
public class HelloWorld {
    public static void main(String[] args) {
        int value = 0; // assignment
        int value2; // declaration

        System.out.println("Hello World");
        System.out.println(value);

        value2 = 19;
        System.out.println(value2);

        float val1 = (float) 1.9, val2;
        System.out.println(val1);

        val2 = val1 * 19;
        System.out.println(val2);

        int x = 9/2; // cast to int = (int) 9/2f
        int y = (int) (9/2d); // casting to int
        System.out.println(9/2f);
        System.out.println(y);

        boolean var;
        var  = true;
        System.out.println(var);

        char my_letter = 'M';
        System.out.println(my_letter);

        /* String basic */
        String name = "Mayank ";
        String l_name = "Patel ";
        int b_day = 19;
        System.out.println(name + l_name + b_day);

        String vr = "100"; // convert from string to int
        System.out.println(Integer.parseInt(vr));

        /* Implicit Casting(Widening)
         * byte(8-bit)->short(16-bit)->int(32-bit)->long(64-bit)->float(32-bit)->double(64-bit)
         */

        /* Explicitly Casting(Narrowing)
         * double->float->long->int->short->byte
         */
        short a1 = 10;
        int a2 = a1;
        System.out.println(a2);

        int b1 = 5000;
        byte b2 = (byte) b1; // explicit typecasting
        System.out.println(b2);
        float f = b1; // float has a range of int
        System.out.println(f);
    }
}
