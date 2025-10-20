package com.mayank.AnonymousInnerClass;

public class Main {
    public static void main(String[] args) {
        new Lock() {
            // Anonymous Inner Class
            @Override
            public void isUnlocked(String key) {
                if (key.equals("qwerty")){
                    System.out.println("Shop is Open.");
                }else{
                    System.out.println("Shop is closed.");
                }
            }
        }.isUnlocked("naman");

    }
}

abstract class Lock{
    public abstract void isUnlocked(String key);
    public void test(){
        System.out.println("test method.");
    }
}