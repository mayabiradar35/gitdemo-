package com.tns.scannerprograms;
import java.util.Scanner;
public class StudentDetails {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		System.out.println("Enter student name");
		String name=sc.nextLine();
		
		System.out.println("Enter the RollNumber");
		int rollno=sc.nextInt();
		
		System.out.println("Enter student age");
		int age=sc.nextInt();
		
		System.out.println("Name : "+name);
		System.out.println("RollNumber : "+rollno);;
		System.out.println("Age : "+age);
	}
}
