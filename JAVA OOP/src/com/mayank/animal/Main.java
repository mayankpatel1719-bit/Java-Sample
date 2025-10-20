package com.mayank.animal;

public class Main {
    public static void main(String[] args) {
        Animal animal = new Animal();
        System.out.println(animal.showInfo());

        Reptile reptile = new Reptile();
        System.out.println(reptile.showInfo());

        Fish fish = new Fish();
        System.out.println(fish.showInfo());
    }
}
