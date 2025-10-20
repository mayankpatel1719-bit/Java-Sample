package com.mayank.ConstructorChaining;

public class Employee {
    int eno;
    String ename;
    Employee(){
        /* Constructor Chaining main()--->default constructor--->parameterized constructor */
        this(10,"Mayank");
        System.out.println("Default Constructor");
        eno = 0;
        ename = null;
    }
    Employee(int eno, String ename){
        this.eno = eno;
        this.ename = ename;
    }
    public void disp(){
        System.out.println(eno + " - " + ename);
    }
}
