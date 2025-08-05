package prac.string;
 

public class Palindrome {

    public static void main(String[] args) {

        StringBuffer s1 = new StringBuffer("madam");
        
          

        StringBuffer original = new StringBuffer(s1); 
        StringBuffer reversed = new StringBuffer(s1).reverse(); 

        boolean p = true;

        for (int i = 0; i < original.length(); i++) {
            if (original.charAt(i) != reversed.charAt(i)) {
                p = false;
                break;
            }
        }

        if (p) {
            System.out.println("Palindrome");
        } else {
            System.out.println("Not a palindrome");
        }
    }
}
