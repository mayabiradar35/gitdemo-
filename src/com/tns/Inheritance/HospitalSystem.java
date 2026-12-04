package com.tns.Inheritance;

import java.util.Scanner;

class Patient{
	String patientname;
	int age;
	
	public Patient(String patientname, int age) {
		super();
		this.patientname = patientname;
		this.age = age;
	}
	void displayPatient() {
		System.out.println("patient name:"+patientname);
		System.out.println("age :"+age);
	}
}
class Appointment extends Patient{
	String doctorname;
	String appointmentdate;
	
	public Appointment(String patientname, int age, String doctorname, String appointmentdate) {
		super(patientname, age);
		this.doctorname = doctorname;
		this.appointmentdate = appointmentdate;
	}
	void displayAppointment() {
		displayPatient();
		System.out.println("doctor :"+doctorname);
		System.out.println("Appointment date :"+appointmentdate);
	}
	
}

class Consulation extends Appointment{
	double consultationfee;
	String diagnosis;
	
	public Consulation(String patientname, int age, String doctorname, String appointmentdate, double consultationfee,
			String diagnosis) {
		super(patientname, age, doctorname, appointmentdate);
		this.consultationfee = consultationfee;
		this.diagnosis = diagnosis;
	}
	
	void displayBill() {
		System.out.println("--hospital bill---");
		displayAppointment();
		System.out.println("dognosis "+diagnosis);
		System.out.println("Cosultationfee : "+consultationfee);
	}
}
public class HospitalSystem {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		
		System.out.println("enter patient name");
		String name=sc.nextLine();
		
		System.out.println("enter patient age");
		int age=sc.nextInt();
		sc.nextLine();
		
		System.out.println("enter doctor name");
		String Dname=sc.nextLine();
		
		System.out.println("enter appointment date");
		String date=sc.nextLine();
		
		System.out.println("enter fee");
		double fee=sc.nextDouble();
		
		System.out.println("enter diagnosis");
		String diagnosis=sc.nextLine();
		
		 Consulation c=new  Consulation(diagnosis, age, diagnosis, diagnosis, fee, diagnosis);
		 c.displayBill();
	}

}