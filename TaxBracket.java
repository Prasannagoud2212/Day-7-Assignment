package com.codegnan.operatorexamples;

import java.util.Scanner;

public class TaxBracket {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		        Scanner sc = new Scanner(System.in);

		        System.out.print("Enter your income: ");
		        double income = sc.nextDouble();

		        double taxRate = (income < 300000) ? 0.05 :
		                         (income <= 1000000) ? 0.10 : 0.15;
		        // Calculate tax
		        double taxAmount = income * taxRate;

		        // Apply 1% bonus if income > 2,000,000
		        double totalTax = (income > 2000000) ? taxAmount + (taxAmount * 0.01) : taxAmount;
		        System.out.println("Income: ₹" + income);
		        System.out.println("Tax Rate: " + (taxRate * 100) + "%");
		        System.out.println("Total Tax to be Paid: ₹" + totalTax);
		        sc.close();
		    }
		

	}


