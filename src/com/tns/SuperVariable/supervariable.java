package com.tns.SuperVariable;
// demo for supervariable

class Product{
	String name="Electronic product";
}
class Laptop extends Product{
	String name="Dell Laptop";
	
	void display() {
		System.out.println("child variable: "+ name);
		System.out.println("Parent variable : "+ super.name);
	}
}
public class supervariable {
	public static void main(String[] args) {
		Laptop l=new Laptop();
		l.display();
	}
}