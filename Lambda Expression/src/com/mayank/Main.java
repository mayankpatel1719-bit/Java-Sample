package com.mayank;

interface Lambda{
    public void demo();
}

public class Main {

    public static void main(String[] args) {

        Lambda lambda = ()->  {System.out.println("Statement 01");
                               System.out.println("Statement 02");};

        lambda.demo();

    }
}
