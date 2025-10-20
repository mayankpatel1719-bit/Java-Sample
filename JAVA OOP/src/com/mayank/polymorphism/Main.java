package com.mayank.polymorphism;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {

       /* Phone phone = new Phone();
        phone.feature();

        Nokia3310 nokia = new Nokia3310();
        nokia.feature();

        Iphone15 i15 = new Iphone15();
        i15.feature();*/

        /* Below Code is concept of Polymorphism
        * Base class e.g. Phone takes multiple forms (Nokia3310, Iphone15 and all).
        */

        List<Phone> phones = new ArrayList<>();
        Phone phone = new Phone();
        Phone nokia = new Nokia3310();
        Phone i15 = new Iphone15();

        phones.add(phone);
        phones.add(nokia);
        phones.add(i15);

        listPhones(phones);


        /*Phone phone; // blank object or Generic Instance in Java or Reference.
        phone = new Nokia3310();
        phone.feature();*/

    }

    private static void listPhones(List<Phone> phones) {
        for (Phone phone: phones) System.out.println(phone.feature());
    }
}
