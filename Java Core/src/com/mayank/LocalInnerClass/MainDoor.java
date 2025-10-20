package com.mayank.LocalInnerClass;

public class MainDoor {
    public static void main(String[] args) {
        Door door = new Door();
        System.out.println(door.isLocked("qwerty"));

        System.out.println("----------------");

        if (door.isLocked(args[1])){
            System.out.println("Door is Locked.");
        }else{
            System.out.println("Door is Unlocked.");
        }
    }
}
