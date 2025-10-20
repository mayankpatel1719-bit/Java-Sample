package com.mayank;

public class Main {

    public static void main(String[] args) {
	// write your code here
        Car car = new Car();
        /*car.setDriver("seated");
        car.setDoors("closed");
        car.setEngine("on");
        car.setSpeed(100);*/
        //System.out.println(car.getDoors());
        System.out.println(car.run()); // Access the method run()

        Smartphone phone = new Smartphone();
        System.out.println(phone.getBrand()); // Access of the getter method
    }
}
