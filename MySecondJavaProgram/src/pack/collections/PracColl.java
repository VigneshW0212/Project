package pack.collections;
import java.util.*;
import java.sql.*;

public class PracColl {

	 public static void main (String[] args) {
		 
		
		 
		 ArrayList <Integer> ilist = new ArrayList<Integer>();
		
		 for(int i=1; i<10;i++)
			 ilist.add(i);
		 System.out.println(ilist);
		 
		for (int i:ilist)
			System.out.println(i);
		
		Iterator<Integer> i = ilist.iterator();
		System.out.println("using iterator");
		
		while(i.hasNext()) {
			System.out.println(i.next());
		}
		
	PriorityQueue <Integer> q = new PriorityQueue<Integer>();
	q.add(3);
	q.add(10);q.add(5);
	q.add(15);
		System.out.println("head is "+q.peek());
		System.out.println("removed "+q.remove());
		System.out.println("head is "+q.peek());
		
	 }
}
