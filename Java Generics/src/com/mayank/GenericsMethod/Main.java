package com.mayank.GenericsMethod;

import java.util.ArrayList;
import java.util.List;

class Data{
    /* Generics Methods */
    public <E> void printListData(List<E> list){
        for (E element:list) {
            System.out.println(element);
        }
    }

    public <E> void printArrayData(E[] arraydata){
        for (E element:arraydata) {
            System.out.println(element);
        }
    }
}

public class Main {
    public static void main(String[] args) {
        List<Integer> list1 = new ArrayList<>();
        list1.add(10);
        list1.add(19);
        list1.add(1);
        list1.add(100);
        list1.add(101);
        list1.add(00);
        new Data().printListData(list1); // anonymous object

        List<String> numbers = new ArrayList<>();
        numbers.add("One");
        numbers.add("Two");
        numbers.add("Three");
        numbers.add("Four");
        System.out.println("-------------------");
        new Data().printListData(numbers);

        System.out.println("-------------------");
        Integer[] intArray = {11,21,31,41,51};
        new Data().printArrayData(intArray);

    }
}
