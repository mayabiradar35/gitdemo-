package com.tns.encapsulation;

class Demo{
	private int number;
	private int age;
	public int getNumber() {
		return number;
	}
	public void setNumber(int number) {
		this.number = number;
	}
	public int getAge() {
		return age;
	}
	public void setAge(int age) {
		this.age = age;
	}
}
public class Encapsulation {
	public static void main(String[] args) {
		Demo d1=new Demo();
		d1.setNumber(10);
		d1.setAge(20);
		System.out.println(d1.getAge());
		System.out.println(d1.getNumber());
		
		Demo d2=new Demo();
		d2.setNumber(34);
		d2.setAge(25);
		System.out.println(d2.getAge());
		System.out.println(d2.getNumber());
	}
	
}
