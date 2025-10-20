package com.mayank;

public class Car {
    private static String doors; // instant variable ; default value of this would be null.
    private String driver; // instant variable
    private static int speed; // instant variable; default value of this would be 0.
    private static boolean ev; // instant variable ; default value of this would be false.
    private static String engine;

    public Car() { // default constructor
        doors = "closed";
        engine = "off";
        driver = "away";
        speed = 0;
    }

    public String getDoors() {
        return doors;
    }

    public static void setDoors(String doors) {
        Car.doors = doors;
    }

    public String getDriver() {
        return driver;
    }

    public void setDriver(String driver) {
        this.driver = driver;
    }

    public static int getSpeed() {
        return speed;
    }

    public static void setSpeed(int speed) {
        Car.speed = speed;
    }

    public boolean isEv() {
        return ev;
    }

    public static void setEv(boolean ev) {
        Car.ev = ev;
    }

    public static String getEngine() {
        return engine;
    }

    public static void setEngine(String engine) {
        Car.engine = engine;
    }

    public String run(){
        if(doors.equals("closed") && engine.equals("on") &&
        driver.equals("seated") && speed > 0){
            String s = "Car is running.";
            return s;
        }else{
            return "Car is not running";
        }
    }
}
