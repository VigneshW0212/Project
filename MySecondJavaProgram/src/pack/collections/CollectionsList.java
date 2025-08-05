package pack.collections;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
public class CollectionsList {
	
	 public static void main (String[] args) {
		 
		 ArrayList<Integer> alist = new ArrayList<Integer>();
		 for(int i=1;i<10;i++)
			 alist.add(i);
		 
		 alist.set(0, 100);
		  // alist.remove(0);
		 System.out.println(alist);
		 
		 ArrayList<String> slist = new ArrayList<String>();
		
			 slist.add("one");
			 slist.add("two");
			 slist.add("three");
			 slist.add("one");
		 System.out.println(slist);
		 
		 ArrayList anylist = new ArrayList();
			
		 anylist.add("one");
		 anylist.add(4);
		 anylist.add("");
		 anylist.add("three");
		 anylist.add(5);
	 System.out.println(anylist);
	 
	 Iterator i = alist.iterator();
	 System.out.println("using iterator " + i.next());
	 
	 System.out.println("while hasNext to print all like for each : ");
	 while(i.hasNext()) {
		 System.out.print(" "+i.next());
	 }
	 System.out.println();
	 
	 LinkedList<String> li = new LinkedList<String>();
	 
	 li.add(0, "hello");
	 li.add(1, "hey");
	 li.add("one");
	 li.add("two");
	 li.add("three");
	 li.addFirst("firstttt");
	 li.offerFirst("updated first");
	 System.out.println(li);
	 System.out.println(li.isEmpty());
	 System.out.println( li.get(0));
	 
	 
	
		 
	 }

}
