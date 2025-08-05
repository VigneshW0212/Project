package prac.string;

public class StringBuild {
public static void main (String[] args) {
		
		StringBuilder b = new StringBuilder("Kumar");
		
		b.append(" Foods");
		System.out.println("After append: " + b);
		
		b.insert(5," tasty");
		System.out.println(b);
		
		b.replace(5, 11, " good");
		System.out.println(b);
		
	     b.delete(5, 10);
	     System.out.println(b);
	     
	     b.reverse();
	     System.out.println(b);
	     
	     b.reverse();
	     System.out.println(b);
		
	      System.out.println("Length: " + b.length());
	      
	      System.out.println("Capacity: " + b.capacity());
	      
	      System.out.println("Character at index 3: " + b.charAt(3));
	      
	      b.setCharAt(3, '*');
	      System.out.println("After setCharAt: " + b);
	      
	       
	            
	}
}
