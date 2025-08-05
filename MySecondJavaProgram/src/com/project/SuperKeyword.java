package com.project;

 class Person{
	 String name;
	 
	 Person(int n){
		  System.out.println("int n");
	  }
	 
	 Person(){
		 
		  System.out.println("empty constructor");
	  }
	 
 
   Person (String name){
           this.name = name;
             System.out.println("parametrised constructor");
             System.out.println(name);
              }
 
            }
 class Employee extends Person{
	 int EmployeeId;
 
 Employee(String name) {
	 super(name);
	 System.out.println("Parametrized child constructor");
	
              }
 Employee (int n){
	 super(n);
	 System.out.println("int n method");
 }
 
  
 }
public class SuperKeyword {
	public static void main(String[] args) {
	//Employee e = new Employee("Ram");
	Employee e = new Employee("Raam");
	
	//e.name="john";
	//System.out.println(e.name);
    
	}

}
