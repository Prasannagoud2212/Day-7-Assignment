package com.codegnan.operatorexamples;

import java.util.Scanner;

public class Agegroupcategirization {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the age of a person");
		int age = sc.nextInt();
		String result = (age<12)?"child":(age>=12 && age<=19)?"Teenager":(age>=20 && age<=64)?"adult":"senior";
		System.out.println("The person age  group is" + result);
		sc.close();

	}

}
