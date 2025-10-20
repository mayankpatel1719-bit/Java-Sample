package com.mayank.LinkedList;

import java.util.LinkedList;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> names = new LinkedList();
        names.add("Mayank");
        names.add("Naman");
        names.add("Neel");
        names.add("Karan");
        names.add("Shreysh");
        System.out.println(names);
        System.out.println("--------------------");

        names.add("John");
        System.out.println(names);
        System.out.println("--------------------");

        names.add(3,"Smit");
        System.out.println(names);
        System.out.println("--------------------");

        names.set(4,"Mocker");
        System.out.println(names);
        System.out.println("--------------------");

        names.remove(3);
        System.out.println(names);
    }
}
