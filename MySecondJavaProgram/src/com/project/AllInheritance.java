package com.project;
// I am trying pull
class Vehicle{
	String brand;
	int year;
	void startEngine() {
		System.out.println("Vehicle Starts");
	}
}
 class Car extends Vehicle{
	 String fueltype;
	 void startEngine() {
		 System.out.println("Car Engine Starts");
	 }
	 void drive() {
		 System.out.println("the car is Driving");
	 }
 }

 class Truck extends Vehicle{
	 int loadCapacity;
	 void startEngine() {
		 System.out.println("Truck Engine Starts");
	 }
	 void haul() {
		 System.out.println("Truck is hauling");
	 }
	 
 }
public class AllInheritance {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Car c = new Car();
		c.brand= "hyundai";
		c.startEngine();
		
		
		Truck t = new Truck();
		t.brand= "man";
		t.startEngine();
		t.loadCapacity = 95;
		t.haul();

	}

}

