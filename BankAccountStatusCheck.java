package com.codegnan.operatorexamples;

import java.util.Scanner;

public class BankAccountStatusCheck {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("enter your account balance");
		double balance = sc.nextDouble();
		String status = (balance>=1000)?"Good Standing":(balance>=500 && balance<=999)?"Low Balance":"Account Overdrwan";
		System.out.println("Account Status: " + status);
		sc.close();
		
 	}

}
