package com.mayank.encapsulation;

public class Main {
    public static void main(String[] args) {
        Person person = new Person("Mayank",25,"Male");
        /* **Encapsulation restricts the access of the  property**
        ** Encapsulation helps to give protection to the property and does not allow giving access of the property**
         * Because of Encapsulation we cannot access the private property of class.
        * So that we need to set the value in case to access new modify value in the main class.
        */
        person.setName("Mayank Patel");
        person.setAge(99);
        System.out.println(person);
    }
}
