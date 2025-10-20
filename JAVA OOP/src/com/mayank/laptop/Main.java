package com.mayank.laptop;

public class Main {
    public static void main(String[] args) {
        Laptop laptop = new Laptop();
        System.out.println(laptop.getProcessor().getBrand());

        Processor p1 = new Processor();
        GraphicsCard g1 = new GraphicsCard();

        Laptop l1 = new Laptop(24.0f, p1, "DDR5", "1 TB", g1, "Multi Layer", "Backlit");
        System.out.println(l1);

    }
}
