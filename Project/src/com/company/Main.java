package com.company;

public class Main {

    public static void main(String[] args) {
	/* (a+b)^2 = a^2 + 2ab + b^2 */

        int a = 25;
        float b = 42.159f;
        // Control + shift + / to comment selected part of code
        int value  = (int) ((a * a) + (2 * (a * b)) + (b * b));

        System.out.println(value);

        int mod = 13%2;
        System.out.println(mod);

        int plus = 5;
        System.out.println(plus++);
        System.out.println(plus);

        int minus = 4;
        System.out.println(minus--);
        System.out.println(minus);

        boolean x = true;
        boolean y = false;

        if( true && true){
            System.out.println("Condition is TRUE");
        } else{
            System.out.println("Condition is FALSE");


        }
        // ternary operator
        int ternary = 10;
        String result = (ternary == 10)?"Ternary is 10":"Ternary is not 10";
        System.out.println(result);

        // Assignment operators
        /*
        x += 5; // x = x + 5
        x -= 5; // x = x - 5
        x *= 5; // x = x * 5
        x /= 5; // x = x / 5
        x %= 5; // x = x % 5
         */
        int ay = 17;
        ay %= 5;
        System.out.println(ay);
    }
}

