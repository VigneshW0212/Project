package prac.string;

public class ExceptionHandling {

	public static void main(String[] args) {
		int a= 10;
		int b =0;
		int[] num = {1,34,56,78};
		String str = null;
		
		
   try {
		   b = 18 / a;     
		 System.out.println( str.length()); 
		 
	 } 
  
   catch (ArithmeticException e) {
		   System.out.println("You cannot divide by zero.");
		   System.out.println(e.getMessage());
		        }
    catch (ArrayIndexOutOfBoundsException e) {
	   System.out.println("You are out of array limit");
	 
	        }
   catch (Exception e) {
	   System.out.println("Something went wrong"+e);
   }
 
    System.out.println(b);
    
    System.out.println("Will execute even if there is an exception");
	}
	
	}
	       
      
		       
		    
	

