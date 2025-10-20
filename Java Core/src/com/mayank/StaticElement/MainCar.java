package com.mayank.StaticElement;

public class MainCar {
    public static void main(String[] args) {
        ToyotaCars tc = new ToyotaCars();
        tc.nonStaticInner.model("Corolla");

        ToyotaCars.Brand.tagLine();
    }
}
