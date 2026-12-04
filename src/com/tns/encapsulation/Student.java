package com.tns.encapsulation;

class test {
	private String name;
	private int age;
	
	public void displayDetails() {
		name="rohit";
		age=32;
		
		System.out.println("Name:"+name);
		System.out.println("Age:"+age);
	}
}
public class Student{
	public static void main(String[] args) {
		test t=new test();
		t.displayDetails();
	}
}
