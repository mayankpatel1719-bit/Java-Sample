package com.mayank.ExceptionHandle;

public class Sample2 {
    public static void main(String[] args) {
        Sample2 s2 = new Sample2();
        try {
            s2.doSomething();
        } catch (ZeroException e) {
            e.printStackTrace();
        }

    }
    class ZeroException extends Exception{

    }
    public void doSomething() throws ZeroException{
        String x = "One";
        if (x.equals("Zero")){
            throw new ZeroException();
        }
        System.out.println("Do Something!");
        /*String s = "Mayank Patel";
        System.out.println(s.replace("Patel","S. Patel"));*/
    }
}
