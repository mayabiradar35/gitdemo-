package com.tns.scannerprograms;

import java.util.Scanner;

public class ElectricalBill {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter customer name:");
		String name=sc.nextLine();
		System.out.println("Enter units comsumed:");
		int units=sc.nextInt();
		
		double bill;
		
		if(units<=100) {
			bill=units*2;
		}
		else if(units<=200) {
			bill=(100*2)+(units-100)*3;
		}
		else {
			bill=(100*2)+(100*3)+(units-200)*5;
		}
		System.out.println("Name : "+name);
		System.out.println("Units : "+units);
		System.out.println("Bill : "+bill);
	}
}
