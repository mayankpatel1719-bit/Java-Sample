package com.mayank.Interface;

public class Iphone implements Phone, IOS {
    public String processor(){
        return "A15";
    }

    @Override
    public int spaceInGb() {
        return 256;
    }

    @Override
    public String airDrop() {
        return "Copy and Paste anywhere in Iphone to Iphone";
    }
}
