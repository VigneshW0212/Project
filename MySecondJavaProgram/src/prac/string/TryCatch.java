package prac.string;

public class TryCatch {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		 int a = 1;
	        int b = 0;
	        int result = 0;

	        try {
	            result = a / b;
	            System.out.println("Result: " + result);
	        } 
	        catch (Exception error){
	           System.out.println("Error: Cannot divide by zero.");
	           // System.out.println(error.getMessage());
	        } 
	        finally {
	            System.out.println("This is the finally block. Will execute even if java catches error");
	        }
	    }
	}



