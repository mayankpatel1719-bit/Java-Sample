package com.mayank.UserInput;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        System.out.println("What is your name?");
        Scanner scanner = new Scanner(System.in);

        System.out.println("How old are you?");

        String name = scanner.nextLine();
        System.out.println("Hello " + name);

        int age = scanner.nextInt();
        System.out.println(name + " is " + age + " years old.");
        scanner.close();
    }
}
