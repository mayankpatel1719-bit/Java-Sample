package com.mayank.Boxing;

import java.util.ArrayList;


class IntWrapper{
    public int num;

    public IntWrapper(int num) {
        this.num = num;
    }

    public int getNum() {
        return num;
    }

    public void setNum(int num) {
        this.num = num;
    }
}

public class Main {
    public static void main(String[] args) {
        // Here Integer is in-built wrapper class.
        // We can not use primitive data types in ArrayList.
        // So, this is known as Autoboxing.
        ArrayList<Integer> numberList = new ArrayList<>();
        numberList.add(19);
        numberList.add(02);
        numberList.add(20);
        numberList.add(25);
        numberList.add(14);
        numberList.add(17);

        System.out.println(numberList);

        System.out.println(numberList.get(3)); // Auto unboxing

        System.out.println(("----------"));

        ArrayList<IntWrapper> numberList2 = new ArrayList<>();
        numberList2.add(new IntWrapper(65)); // is known as "Boxing".
        System.out.println(numberList2.get(0)); // it gives only Object as an output.

        System.out.println(numberList2.get(0).getNum()); // Known as "UnBoxing".

    }
}
