package com.mayank.WildCard;

import java.util.ArrayList;
import java.util.List;

class Vehicle{

    private int id;

    public Vehicle(int id) {
        this.id = id;
    }

    @Override
    public String toString() {
        return "Vehicle{" + "id=" + id + '}';
    }
}

class Car extends Vehicle{

    private String model;

    public Car(int id, String model) {
        super(id);
        this.model = model;
    }

    @Override
    public String toString() {
        return "Car{" + "model='" + model + '\'' + "} " + super.toString();
    }
}

public class Main {
    public static void main(String[] args) {
        List<Vehicle> list = new ArrayList<>();
        list.add(new Vehicle(1));
        list.add(new Vehicle(2));
        list.add(new Vehicle(3));
        list.add(new Vehicle(4));

        list.add(new Car(11,"S40"));
        list.add(new Car(21,"SUV"));
        list.add(new Car(31,"LXI"));

        //System.out.println(list);
        Main.display(list);

    }
    /*
    * Upper bound by using extends keyword
    * Inner bound by using super keyword
    */
    public static void display(List<? super Vehicle> list){
        for (Object obj: list) {
            System.out.println(obj);
        }
    }
}
