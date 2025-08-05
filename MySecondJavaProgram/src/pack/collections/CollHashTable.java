package pack.collections;
import java.util.Hashtable;

public class CollHashTable {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
	
		        Hashtable<Integer, String> students = new Hashtable<>();

		     
		        students.put(101, "RAm");
		        students.put(102, "Bob");
		        students.put(103, "Kumar");
		        students.put(103, "Charlie");
		        students.put(106, "");
		        students.put(107, "");
		    
		        System.out.println("Hashtable: " + students);
		        System.out.println("Student with ID 102: " + students.get(102));
		        students.remove(103);
		        System.out.println("Contains key 101? " + students.containsKey(101));
		        System.out.println("Contains value 'ram'? " + students.containsValue("RAm"));
		    
		    }

	}


