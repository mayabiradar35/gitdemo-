package com.tns.scannerprograms;

import java.util.Scanner;

public class AtmSystem {
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		double balance=10000;
		int choice=0;
		
		while(choice!=4) {
			System.out.println("__ATM Menu__");
			System.out.println("1.Check Balance");
			System.out.println("2.Deposit Money");;
			System.out.println("3.Money Withdraw");
			System.out.println("4.Exit");
			
			System.out.println("Enter your choice:");
			choice=sc.nextInt();
			
			if(choice==1) {
				System.out.println("Available Balance:"+balance);
			}
			else if(choice==2) {
				System.out.println("Enter deposit amount:");
				double deposit=sc.nextDouble();
				
				if(deposit>0) {
					balance=balance+deposit;
					System.out.println("Deposit Successful");
					System.out.println("Updated balance:"+balance);
				}else {
					System.out.println("Invalid deposit amount");
				}
			}
			else if(choice==3) {
				System.out.println("Enter withdraw amount:");
				double withdraw=sc.nextDouble();
				
				if(withdraw>0) {
					if(withdraw<=balance) {
						balance=balance-withdraw;
						System.out.println("Withdraw successfully");
						System.out.println("Remaining Balance: "+balance);
					}else {
						System.out.println("Insufficient Balance");
					}
				}
			}
		}
	}
}
