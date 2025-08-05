package prac.string;

public class Stringbuff {
 
	public static void main (String[] args) {
		
		StringBuffer s = new StringBuffer("Kumar");
		
		s.append(" Foods");
		System.out.println("After append: " + s);
		
		s.insert(5," tasty");
		System.out.println(s);
		
		s.replace(5, 11, " good");
		System.out.println(s);
		
	     s.delete(5, 10);
	     System.out.println(s);
	     
	     s.reverse();
	     System.out.println(s);
	     
	     s.reverse();
	     System.out.println(s);
		
	      System.out.println("Length: " + s.length());
	      
	      System.out.println("Capacity: " + s.capacity());
	      
	      System.out.println("Character at index 3: " + s.charAt(3));
	      
	      s.setCharAt(3, '*');
	      System.out.println("After setCharAt: " + s);
	       
	            
	}
}
