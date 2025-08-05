package org.oops;

public class MainClass {

	public static void main(String[] args) {
		Car c = new Car();
		c.year = 2022;
  	    System.out.println(c.year);
  	    
		c.setCarNo(1234);
		System.out.println(c.getCarNo());
		
		c.setOwnerName("Kumar");
		System.out.println(c.getOwnerName());
		
		c.Model = "BYD";
		System.out.println(c.Model);
		

	}

}
