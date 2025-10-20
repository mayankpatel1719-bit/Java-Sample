package com.mayank.StaticElement;

public class ToyotaCars {

    NonStaticInner nonStaticInner = new NonStaticInner();

    private int x = 10;

    public static class Brand{
        private static String brandName = "Toyota";
        public static void tagLine(){
            System.out.println("Most Reliable Car.");
        }
    }

    public class NonStaticInner{
        public void model(String model){
            System.out.println("Making of the car: " + model);
            System.out.println("Brand Name: " + Brand.brandName);
            System.out.println("Value of X is: " + x);
        }
    }

    public NonStaticInner getNonStaticInner(){
        return nonStaticInner;
    }
}
