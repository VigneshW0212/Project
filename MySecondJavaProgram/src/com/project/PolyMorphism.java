package com.project;

public class PolyMorphism {

	void sum() {
		System.out.println("Empty method");
	}
	void sum(int a) {
		System.out.println("Cannot sum 1 value"+"value:"+a);
	}
	void sum(int a, int b) {
		int c = a+b;
		System.out.println("Sum : " +c);
	}
	void sum(int a, int b, int c) {
		int x = a+b+c;
		System.out.println("Sum : " +x);
	}
	void sum(String a) {
		System.out.println(a);
	}
	
	public static void main (String[] args) {
		
		PolyMorphism obj = new PolyMorphism();
		obj.sum();
		obj.sum(1);
		obj.sum(10,2);
		obj.sum(10,2,100);
		obj.sum("String");
		
	}
}
