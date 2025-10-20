package com.mayank.AnonymousObject;

public class Main {
    public static void main(String[] args) {

        /* Anonymous object is created only once, and later it is die. And garbage collection is done.
        *  Here lock is anonymous object.
        *  Anonymous means an object without name and object has a special kind of property.
        *  If we want to use object only one time; anonymous object is the perfect choice.
        */

        //Lock lock = new Lock();

        System.out.println(args[0]);

        System.out.println("------------------");

        if (new Lock().getCode() == args[0]){ // here we are using new Lock() object directly for only one-time usage.
            System.out.println("The door is now open.");
        }else{
            System.out.println("The door is closed.");
        }

    }
}
