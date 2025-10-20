package com.mayank.Stack;

import java.util.Stack;

public class Main {
    public static void main(String[] args) {
        Stack<Integer> numbers = new Stack();
        numbers.push(19);
        numbers.push(20);
        numbers.push(21);
        numbers.push(22);
        numbers.push(23);
        numbers.push(24);// LIFO --> Last In First Out

        System.out.println(numbers);

        System.out.println("--------------");
        System.out.println(numbers.isEmpty());

        System.out.println("--------------");
        System.out.println(numbers.search(20));

        System.out.println("--------------");
        System.out.println(numbers.pop());
        System.out.println(numbers);
    }
}
