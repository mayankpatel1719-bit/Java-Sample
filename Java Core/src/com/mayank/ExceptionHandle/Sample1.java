package com.mayank.ExceptionHandle;

import java.io.FileNotFoundException;
import java.io.FileReader;

public class Sample1 {
    public static void main(String[] args) {
        Sample1 s1 = new Sample1();
        try {
            s1.doSomething();
        } catch (FileNotFoundException e) {
            e.printStackTrace();
        }
    }
    public void doSomething() throws FileNotFoundException {
        FileReader in = new FileReader("text.txt");
        System.out.println("Do Something!");
    }
}
