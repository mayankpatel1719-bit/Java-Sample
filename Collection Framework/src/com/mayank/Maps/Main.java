package com.mayank.Maps;

import java.util.HashMap;
import java.util.Map;

public class Main {
    public static void main(String[] args) {

        /* Natural Sequence is not guaranteed */

        Map<String, String> map = new HashMap<>();
        map.put("A1", "Mayank");
        map.put("A2", "Naman");
        map.put("A3", "Neel");
        map.put("A4", "Karan");
        map.put("A5", "Shrey");

        System.out.println(map);
        System.out.println("-----------");

        for (String key : map.keySet()) {
            System.out.println("Key: " + key + " Value: " + map.get(key));
        }

        System.out.println("-----------");

        for (Map.Entry<String,String> entry: map.entrySet()) {
            System.out.println("Key: " + entry.getKey() + " Value: " + entry.getValue());
        }

    }
}
