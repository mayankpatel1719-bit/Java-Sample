package com.mayank.StaticElement;

public class Outer {
    public static class Inner{
        public static int x = 10;
        public static void staticMessage(){
            System.out.println("Hello Static.");
        }
    }

    public class NonStaticInner{
        public void nonStaticMessage(){
            System.out.println("Hello Non Static.");
        }
    }
}
