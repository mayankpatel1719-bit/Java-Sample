package com.mayank.DeadLock;

import java.util.concurrent.TimeUnit;
import java.util.concurrent.locks.Lock;
import java.util.concurrent.locks.ReentrantLock;

public class Main {
    static Lock lock1 = new ReentrantLock();
    static Lock lock2 = new ReentrantLock();

    public static void main(String[] args) throws InterruptedException {

        Thread thread1 = new Thread(new Runnable() {
            @Override
            public void run() {
                boolean flagLock1 = false;
                boolean flagLock2 = false;
                while(true){
                    try {
                        flagLock1 = lock1.tryLock(10, TimeUnit.MILLISECONDS);
                        flagLock2 = lock2.tryLock(10, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }finally {
                        if (flagLock1){
                            System.out.println("Thread1, Lock1");
                            lock1.unlock();
                        }
                        if (flagLock2){
                            System.out.println("Thread1, Lock2");
                            lock2.unlock();
                        }
                        if (flagLock1 && flagLock2){
                            break;
                        }
                    }
                }
            }
        });

        Thread thread2 = new Thread(new Runnable() {
            @Override
            public void run() {
                boolean flagLock1 = false;
                boolean flagLock2 = false;
                while(true){
                    try {
                        flagLock1 = lock1.tryLock(10, TimeUnit.MILLISECONDS);
                        flagLock2 = lock2.tryLock(10, TimeUnit.MILLISECONDS);
                    } catch (InterruptedException e) {
                        e.printStackTrace();
                    }finally {
                        if (flagLock1){
                            System.out.println("Thread2, Lock1");
                            lock1.unlock();
                        }
                        if (flagLock2){
                            System.out.println("Thread2, Lock2");
                            lock2.unlock();
                        }
                        if (flagLock1 && flagLock2){
                            break;
                        }
                    }
                }
            }
        });

        thread1.start();
        thread2.start();
        thread1.join();
        thread2.join();

        System.out.println("Main Thread!");
    }
}