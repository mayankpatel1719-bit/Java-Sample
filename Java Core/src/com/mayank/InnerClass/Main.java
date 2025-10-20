package com.mayank.InnerClass;

public class Main {
    public static void main(String[] args) {
        Shop shop = new Shop();
        shop.shopStatus();
        shop.getLock().setLocking(false);
        System.out.println("--------------");
        shop.shopStatus();
    }
}
