package org.oops;

public class SimpleAbstarction {
	
	public static void main(String[] args) {
        // Create different vehicles
        Vehicle myCar = new Carr("Toyota", "Camry");
        Vehicle myBike = new Bike("Honda", "CBR");
        Vehicle myTruck = new Truck("Ford", "F-150");
        
        myCar.start();
        myBike.displayInfo();
	}
}
