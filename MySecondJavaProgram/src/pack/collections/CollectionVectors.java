package pack.collections;
import java.util.Vector;
import java.util.ArrayList;
import java.util.Collection;
public class CollectionVectors {
	
	 public static void main (String[] args) {
		 
		 
		 ArrayList<String> slist = new ArrayList<String>();
		
			 slist.add("one");
			 slist.add("two");
			 slist.add("three");
			 slist.add("one");
		 
		 Vector<String> fruits = new Vector<>();

	        fruits.add("Apple");
	        fruits.add("Banana");
	        fruits.add("Cherry");
	        fruits.add("Mango");
	        System.out.println("Initial Vector: " + fruits);
	        
	        fruits.add(1, "Orange");
	        System.out.println("After adding 'Orange' at index 1: " + fruits);
	        
	        fruits.set(3, "Grapes");
	        System.out.println("After setting index 3 to 'Grapes': " + fruits);
	        
	        fruits.addAll(slist);
	        System.out.println("After adding another collection  " + fruits);
	        
	        for(String fruit: fruits) {
	        	System.out.println(fruit);
	        }
	        
	             
	 }
}
