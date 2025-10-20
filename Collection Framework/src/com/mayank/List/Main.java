package com.mayank.List;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        LinkedList<String> list1 = new LinkedList();
        list1.add("Brampton");
        list1.add("Toronto");
        list1.add("Mississauga");

        ArrayList<String> list2 = new ArrayList();
        list2.add("New York");
        list2.add("Florida");
        list2.add("California");

        new Main().printList(list2);

    }
     void printList(List<String> list){
        for (String name: list) {
            System.out.println(name);
        }

    }
}
