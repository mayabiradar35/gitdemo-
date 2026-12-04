package com.tns.Polymorphism;

class Calculator{
	int add(int a , int b) {
		return a+b;
	}
	int add(int a , int b , int c) {
		return a+b+c;
	}
	double add(double a , double b) {
		return a+b;
	}
}
public class MethodOverloading {
	public static void main(String[] args) {
		Calculator c=new Calculator();
		System.out.println("Addition1:"+c.add(5,5));
		System.out.println("Addition2:"+c.add(4, 6, 6));
		System.out.println("Addition3:"+c.add(3.4, 4.8));
	}
}
