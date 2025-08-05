package prac.string;

public class Comparestrings {
	 
	   public void method(String s1, String s2) {
		   if(s1.equals(s2)) {
			   System.out.println("Using method strings are equal");
		   }else {
			   System.out.println("Using method strings are not equal");
		   }
	   }
  
	   public void operator(String s1, String s2) {
		   if(s1==s2) {
			   System.out.println("Using operator strings are equal");
		   } else {
			   System.out.println("Using operator strings are not equal");
		   }
	   }
	   
	   
	public static void main (String[] args) {
		Comparestrings obj = new Comparestrings();
		
		String s1 = new String("hello");
		String s2 = new String("hello");
			
	obj.method(s1,s2);
	obj.operator(s1,s2);
	    
	 String s3 ="go";
	 String s4 ="go";
	 obj.method(s3,s4);
		obj.operator(s3,s4);
	    
	
		
	}
}
