package com.project;

class Animal{
	void eat() {
	System.out.println("This animal Eats");
}
	}
class Dog extends Animal{
	void bark() {
	System.out.println("This dog barks");
}
	}
class Lion extends Dog {
	void roars() {
	System.out.println("This Lion roars");
}
	}

class Cat extends Animal{
	void purs() {
	System.out.println("This cat purs");
}
	}
public class MainInheritanceClass { // multi level inheritance, hierarchial & hybrid
  
	public static void main(String[] args) {
		Cat obj = new Cat ();
		obj.eat();
		
		

	}

}
