package pack.collections;
import java.util.ArrayDeque;
import java.util.Deque;
public class CollDeq {
	public static void main(String[] args) {
		
		Deque<String> deque = new ArrayDeque<>();

    
        deque.add("Apple");
        deque.add("Banana");
        deque.offer("Cherry"); 
        System.out.println("Deque after add and offer: " + deque);

   
        deque.addFirst("Mango");
        deque.offerFirst("Orange");
        System.out.println("Deque after " + deque);

        
        deque.addLast("Pineapple");
        deque.offerLast("Grapes");
        System.out.println("Deque after " + deque);

    
        System.out.println("First Element: " + deque.getFirst());
        System.out.println("Last Element: " + deque.getLast());

     
        System.out.println("Peek First: " + deque.peekFirst());
        System.out.println("Removed Last: " + deque.removeLast());
        
        System.out.println("Does deque contain 'Banana'? " + deque.contains("Banana"));

        System.out.println("Size of deque: " + deque.size());

        deque.clear();
        System.out.println("Deque after clear(): " + deque);
    }
	}


