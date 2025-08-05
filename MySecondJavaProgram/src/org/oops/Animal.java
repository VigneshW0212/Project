package org.oops;

public interface Animal {

	public void animalSound();

	public void sleep();
	
	  
	  public default void display() {
	  System.out.println("I can define methods in interface if i use default "); }
	  
	 
}
