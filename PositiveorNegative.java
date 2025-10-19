package com.codegnan.operatorexamples;

import java.util.Scanner;

public class PositiveorNegative {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the number");
		int number = sc.nextInt();
		String result = (number > 0) ? "positive" : (number < 0 ? "Negative" : "Zero");
        System.out.println(number + "is" + result);
        sc.close();
	}

}
