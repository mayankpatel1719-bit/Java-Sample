package com.mayank.Boxing;

import java.util.ArrayList;

public class BehindTheScene {
    public static void main(String[] args) {
        ArrayList<Double> numList = new ArrayList();
        numList.add(Double.valueOf(25.5)); // Autoboxing
        System.out.println(numList);

        System.out.println(numList.get(0).doubleValue()); // Auto-Unboxing
    }
}
