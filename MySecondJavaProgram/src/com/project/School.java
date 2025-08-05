package com.project;


public class School {
	
	int classname;
	String section;
	int noofstu;
	 
	public School(int a, String b, int c){
		classname =a;
		section = b;
		noofstu = c;
	}
	School(){
		System.out.println("Empty Constructor");
	}
	School(int a, String b){
		classname =a;
		section = b;
	}
	
	
 public static void main (String[] args) {
	 
	 School obj = new School(8,"C",52);
	 
	 School obj1 = new School(3,"A",47);

	 School emp = new School();
	 
	 //School emp1 = new School(5,"F");
	 
	// System.out.println(obj1.noofstu);
	 System.out.println(obj1.classname);
 }
}
