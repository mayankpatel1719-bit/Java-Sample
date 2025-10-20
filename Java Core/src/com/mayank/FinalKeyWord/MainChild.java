package com.mayank.FinalKeyWord;

public class MainChild {
    public static void main(String[] args) {

        Child child = new Child();
        System.out.println(child.getX()); // child.x gives output 10 also.

        System.out.println("---");

        Child child2 = new Child(19);
        System.out.println(child2.getX());

    }
}
