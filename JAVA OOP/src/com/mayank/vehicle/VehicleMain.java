package com.mayank.vehicle;

import com.mayank.vehicle.Bike;

public class VehicleMain {
    public static void main(String[] args) {
        Bike bike = new Bike(2, 2, 20, "LED", "Petrol", "Short");

        System.out.println(bike.run());
    }
}
