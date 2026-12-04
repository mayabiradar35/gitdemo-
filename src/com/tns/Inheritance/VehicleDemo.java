package com.tns.Inheritance;

import java.util.Scanner;

class Vehicle{
	String brand;
	double rentperday;
	public Vehicle(String brand, double rentperday) {
		super();
		this.brand = brand;
		this.rentperday = rentperday;
	}
	void displayDetails() {
		System.out.println("Brand:"+brand);
		System.out.println("Rentperday:"+rentperday);
	}
}
class Car extends Vehicle{
	int seatingCapacity;

	public Car(String brand, double rentperday, int seatingCapacity) {
		super(brand, rentperday);
		this.seatingCapacity = seatingCapacity;
	}
	void calculaterent(int days){
		double total=rentperday*days;
		System.out.println("rental details :");
		System.out.println("seating capcity :"+seatingCapacity);
		System.out.println("rental days :"+days);
		System.out.println("Total rent"+total);
	}
}

public class VehicleDemo{
public static void main(String[] args) {
	Scanner sc=new Scanner(System.in);
	System.out.println("enter vehicle brand");
	String brand=sc.nextLine();
	
	System.out.println("enter rent per day");
	double rent=sc.nextDouble();
	
	System.out.println("enter seating capcity");
	int seats=sc.nextInt();
	
	System.out.println("enter rental days");
	int days=sc.nextInt();
	
	Car c=new Car(brand,rent,seats);
	c.calculaterent(days);
}
}