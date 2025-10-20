package com.mayank.New;

import java.util.LinkedList;
import java.util.List;

class Data{
    private Object object;

    public Data(Object object) {
        this.object = object;
    }

    @Override
    public String toString() {
        return object.toString();
    }

    public Object getObject() {
        return object;
    }
}

class Name{
    private String name;

    public Name(String name) {
        this.name = name;
    }

    @Override
    public String toString() {
        return name;
    }
}

public class Main {

    public static void main(String[] args) {
	// write your code here

        List<Data> elements = new LinkedList<>();
        elements.add(new Data("Mayank"));
        elements.add(new Data(19));
        elements.add(new Data(19.12));
        elements.add(new Data("Kevin"));
        elements.add(new Data(new Name("Mayank Patel")));
        System.out.println(elements);

        Data x = new Data(new Name("MAYANK"));
        System.out.println(x.getObject());

        String y = new Data("Naman Patel").toString();
        System.out.println(y);
    }
}
