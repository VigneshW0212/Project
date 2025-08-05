package prac.string;

public class StringMethods {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
    String message = "Practice String Methods.";
    
    System.out.println(message.concat("added string"));
    
    System.out.println("Original String: " + message + "");
    
    System.out.println("Length : " + message.length());
    
    System.out.println("UpperCase :" + message.toUpperCase());
    
    System.out.println("LowerCase :" + message.toLowerCase());
    
    System.out.println("Trimmed :"+message.trim()+"");
    
    System.out.println("Char at an index :"+message.charAt(2));
    
    System.out.println("Substring from index to index : " + message.substring(1, 4));
    
    System.out.println("Contains 'character': " + message.contains("ethod"));
    
    System.out.println("Index of 'character': " + message.indexOf("M"));
    
    System.out.println("Starts with 'Character': " + message.startsWith("Pra"));
 
    System.out.println("Ends with 'Character  ': " + message.endsWith("."));
    
    System.out.println("Replace 'char' with 'another char': " + message.replace("Methods", "Functions"));
   
    
	}

}
