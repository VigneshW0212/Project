package pack.collections;
import java.util.HashSet;

public class ColleHashSet {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        HashSet<String> fruits = new HashSet<>();

		        fruits.add("Apple");
		        fruits.add("Banana");
		        fruits.add("Mango");
		        fruits.add("Apple"); 
	    
		        System.out.println("HashSet: " + fruits);
		        System.out.println("Contains Mango? " + fruits.contains("Mango"));
		        fruits.remove("Banana");
		        System.out.println("Size: " + fruits.size());
	     
		    }
	}


