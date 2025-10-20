package com.mayank.Queues;

import java.util.Queue;
import java.util.concurrent.ArrayBlockingQueue;
import java.util.concurrent.LinkedBlockingDeque;

public class Main {
    public static void main(String[] args) {

        /* FIFO - First In First Out */

        Queue queue = new LinkedBlockingDeque();
        queue.add(19);
        //queue.add(null); // It gives an error since null value is not allowed in Queue.
        queue.add(02);
        queue.add(20);
        queue.add(25);
        queue.add(1);

        System.out.println(queue);
        System.out.println("--------");

        Queue<Integer> q = new ArrayBlockingQueue<>(5);

        System.out.println(queue.poll());
        System.out.println("--------");
        try {
            q.offer(1);
            q.offer(2);
            q.offer(3);
            q.offer(4);
            q.offer(5);
            //q.add(6); // It gives an error as it is out of an index capacity.
            System.out.println(queue.offer(6));
            q.remove();
            q.offer(7);

            System.out.println(q);
        } catch (Exception e) {
            System.out.println("Something went wrong");
        }
    }
}
