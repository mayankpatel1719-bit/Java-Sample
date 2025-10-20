package com.mayank.vehicle;

public class Bike extends Vehicle {
    private String handle;

    // getter method to get the value of Handle
    public String getHandle() {
        return handle;
    }

    public Bike() { // default constructor
        handle = "short";
    }

    // Parameterized Constructor
    public Bike(int wheels, int seats, int fuelTank, String light, String engine, String handle) {
        super(wheels, seats, fuelTank, light, engine);
        this.handle = handle;
    }
    @Override
    public String run(){
        return "Running Bike.";
    }

    @Override
    public String toString() {
        return "Bike{" +
                "handle='" + handle + '\'' +
                "} " + super.toString();
    }
}
