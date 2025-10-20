package com.mayank.Abstract;

public class Main {
    public static void main(String[] args) {
        Person john = new John();
        john.eat();
        john.speak();

        System.out.println("---------------");

        Person naman = new Naman();
        naman.speak();
        naman.eat();

        System.out.println("---------------");

        Person p = new Person() {
            @Override
            public void eat() {
                System.out.println("Eat Good Food!");
            }
        };
        p.eat();
        p.speak();


    }
}
