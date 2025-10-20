package com.mayank.Interface;

public class Main {

    public static void main(String[] args) {
	// write your code here
        SamsungPhone phone1 = new SamsungPhone();
        String p = phone1.processor();
        System.out.println(p);
        System.out.println(phone1.spaceInGb());

        System.out.println("-----------------");

        Iphone phone2 = new Iphone();
        String s;
        s = phone2.processor();
        System.out.println(s);
        System.out.println(phone2.spaceInGb());
        System.out.println(phone2.airDrop());

        System.out.println("-----------------");

        Phone phone = new SamsungPhone();
        String x = phone.processor();
        System.out.println(x);
        System.out.println(phone.spaceInGb());
    }
}
