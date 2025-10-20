package com.mayank.Test;

import java.util.ArrayList;

public class Main {

    public static void main(String[] args) {
	// write your code here
        ArrayList<String> listNames = new ArrayList<>();
        listNames.add("Mayank");
        listNames.add("Naman");
        listNames.add("Neel");
        listNames.add("Vatsal");
        listNames.add("Romil");

        System.out.println(listNames);
        System.out.println("--------");

        for (String temp: listNames) {
            System.out.println(temp);
        }
        System.out.println("--------");
        System.out.println(listNames.get(3));

        System.out.println("--------");
        System.out.println(listNames.remove("Romil"));
        System.out.println(listNames);

        System.out.println("---------");
        System.out.println(listNames.set(3,"Mocker"));
        System.out.println(listNames);

        System.out.println("--------");
        System.out.println(listNames.indexOf("Naman"));
    }
}
