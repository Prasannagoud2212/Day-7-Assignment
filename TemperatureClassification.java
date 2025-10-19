package com.codegnan.operatorexamples;

import java.util.Scanner;

public class TemperatureClassification {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the Temperature");
		double temp = sc.nextDouble();
		String Temperature = (temp>30)?"Hot":(temp>=15 && temp<=30)?"Moderate":"Cold";
		System.out.println("The weather is " + Temperature);
		sc.close();
	}

}
