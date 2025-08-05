package prac.string;

public class Prac {
	
	static void checkAge(int age) throws Exception  {
        if (age < 18) {
        	 throw new Exception("This is Manually thrown Exception");
        } else {
            System.out.println("You are eligible to vote!");
        }
    }

    public static void main(String[] args) {
   try {
         checkAge(11);
   } catch (Exception e) {
      System.out.println("exceptio caught"+e);
    }
}
}