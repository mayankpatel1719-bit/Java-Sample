package com.mayank.StaticElement;

public class Main {
    public static void main(String[] args) {
        Test obj1 = new Test();
        System.out.println("Obj 1: " + obj1.getStaticVar());

        System.out.println("---------");

        obj1.setStaticVar(19);
        System.out.println("Updated Obj 1: " + obj1.getStaticVar());

        System.out.println("---------");

        Outer.Inner.staticMessage();
        System.out.println("---------");
        System.out.println(Outer.Inner.x);
    }
}
