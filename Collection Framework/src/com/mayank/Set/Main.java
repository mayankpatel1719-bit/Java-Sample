package com.mayank.Set;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

public class Main {
    public static void main(String[] args) {
        Set set = new HashSet(); // Faster but it doesn't follow any natural order.

        Set s = new LinkedHashSet(); // not fast like set but follow natural order.

        for (int i = 30; i >= 0; i-- ){
            set.add("A" + i);
        }

        for (int j = 0; j <= 10; j++ ){
            s.add("B" + j);
        }
        System.out.println(set);
        System.out.println("----------------------------------------");
        System.out.println(s);
    }
}
