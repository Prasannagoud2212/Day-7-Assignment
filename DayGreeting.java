package com.codegnan.operatorexamples;

import java.util.Scanner;

public class DayGreeting {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter the hour of the day");
		int hour = sc.nextInt();
		String greetings = (hour>=5 && hour<=12)?"GoodMorning":(hour>=12 && hour<=17)?"GoodAfternoon":(hour>=17 && hour<=22)?"GoodEvening":"GoodNight";
        System.out.println(greetings);
        sc.close();
	}

}
