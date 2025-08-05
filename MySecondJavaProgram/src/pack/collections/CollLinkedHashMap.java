package pack.collections;
import java.util.LinkedHashMap;

public class CollLinkedHashMap {

	public static void main(String[] args) {
		// TODO Auto-generated method stub

		        LinkedHashMap<String, Integer> scores = new LinkedHashMap<>();

		     
		        scores.put("Math", 85);
		        scores.put("Science", 90);
		        scores.put("English", 88);
		        System.out.println("LinkedHashMap: " + scores);

		        System.out.println("Science score: " + scores.get("Science"));

		        scores.put("English", 92); 
		        System.out.println("Updated scores: " + scores);

		        scores.remove("Math");
		        System.out.println("Contains 'Math'? " + scores.containsKey("Math"));

		        scores.clear();
		        System.out.println("After clear(): " + scores);
		    }
}


