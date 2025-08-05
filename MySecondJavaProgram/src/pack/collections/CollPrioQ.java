package pack.collections;

import java.util.PriorityQueue;

public class CollPrioQ {
	
    public static void main(String[] args) {


        PriorityQueue<Integer> q = new PriorityQueue<Integer>();
        q.add(30);
        q.add(10);
        q.add(20);
        q.offer(5);
        
        System.out.println("PriorityQueue: " + q);
        System.out.println("head: " + q.peek());
        
        int removed = q.poll();
        System.out.println("Removed element using poll(): " + removed);
        System.out.println("Queue after poll " + q);
        
        q.remove();
        System.out.println("Queue after removing 20: " + q);
        
        System.out.println("Size of the queue: " + q.size());
   
    }
}
