package com.codegnan.operatorexamples;

import java.util.Scanner;

public class ShopingDiscount {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the totalShoping amount");
		double amount = sc.nextDouble();
		double discount = (amount >= 1000)?amount * 0.2:(amount <= 999)?amount*0.1:0;
		double finalAmount = amount-discount;
		System.out.println("Discount applied:" + discount);
		System.out.println("Total amount to pay: " + finalAmount);
		sc.close();

	}

}
