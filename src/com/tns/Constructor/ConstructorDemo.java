package com.tns.Constructor;
class Mobile{
	String brand;
	String model;
	double price;
	Mobile(){
		brand="Apple";
		model="i19";
		price=23421;
	}
	void display() {
		System.out.println("Brand:"+brand);
		System.out.println("Model:"+model);
		System.out.println("Price:"+price);
	}
}
public class ConstructorDemo {
	public static void main(String[] args) {
		Mobile m=new Mobile();
		m.display();
	}
}
