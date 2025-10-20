package com.mayank.ExceptionHandle;

public class Sample {
    public static void main(String[] args) {
        int y = 0,x;

        try{
            System.out.println("The divide by 0 exception");
            x = (y = 10*10) / 0;

        }catch(ArithmeticException e){
            System.out.println("Arithmetic Exception");

        }catch(Exception e){
            System.out.println("Divide by 0 Exception");
            System.out.println(e);
            e.printStackTrace();

        }finally {
            System.out.println(y);
        }
    }
}
