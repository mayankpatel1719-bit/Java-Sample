package com.mayank.vehicle;

public class Vehicle {
    private int wheels;
    private int seats;
    private int fuelTank;
    private String light;
    private String engine;

    public Vehicle() { // default constructor of Vehicle Class
        engine = "Petrol";
        wheels = 4;
        seats = 4;
        fuelTank = 20;
        light = "LED";
    }

    // Parameterized Constructor
    public Vehicle(int wheels, int seats, int fuelTank, String light, String engine) {
        this.wheels = wheels;
        this.seats = seats;
        this.fuelTank = fuelTank;
        this.light = light;
        this.engine = engine;
    }

    public int getWheels() {
        return wheels;
    }

    public int getSeats() {
        return seats;
    }

    public int getFuelTank() {
        return fuelTank;
    }

    public String getLight() {
        return light;
    }

    public String getEngine() {
        return engine;
    }

    public String run(){
        return "Running Vehicle.";
    }

    @Override
    public String toString() {
        return "Vehicle{" +
                "wheels=" + wheels +
                ", seats=" + seats +
                ", fuelTank=" + fuelTank +
                ", light='" + light + '\'' +
                ", engine='" + engine + '\'' +
                '}';
    }
}
