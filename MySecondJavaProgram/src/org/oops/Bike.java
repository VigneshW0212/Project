package org.oops;

public class Bike extends Vehicle {
	 public Bike(String brand, String model) {
	        super(brand, model);
	    }
	    
	    
	    public void start() {
	        System.out.println("Bike started with kick start!");
	    }
}
