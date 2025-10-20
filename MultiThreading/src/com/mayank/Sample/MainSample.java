package com.mayank.Sample;

import java.util.Random;

import static java.lang.Thread.sleep;

class Counter implements Runnable{
    private int threadNo;

    public Counter(int threadNo) {
        this.threadNo = threadNo;
    }

    @Override
    public void run() {
        for (int i = 0; i < 10; i++){
            try{
                Random random = new Random();
                sleep(random.nextInt(1000));
            } catch (InterruptedException e) {
                e.printStackTrace();
            }
            System.out.println("Thread No: " + threadNo + " and Iteration No: " + i);
        }
    }
}

public class MainSample {
    public static void main(String[] args) {

        Thread thread1 = new Thread(new Counter(1));
        Thread thread2 = new Thread(new Counter(2));

        thread1.start();
        thread2.start();
    }
}
