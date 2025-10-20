package com.mayank.Queues;

import java.util.Deque;
import java.util.concurrent.LinkedBlockingDeque;

public class DequeueMain {
    public static void main(String[] args) {

        Deque<Integer> deque = new LinkedBlockingDeque<>();
        deque.offer(11);
        deque.offer(12);
        deque.offer(13);
        deque.offer(14);
        deque.offer(15);

        System.out.println(deque);

        deque.addFirst(1);
        deque.removeLast();

        System.out.println(deque);


    }
}
