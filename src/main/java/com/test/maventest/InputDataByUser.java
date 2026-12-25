package com.test.maventest;

import java.util.Scanner;

public class InputDataByUser {

	public static void main(String[] args) {
	 
		Scanner scn = new Scanner(System.in);
		
		System.out.println("Enter your age");
		int age = scn.nextInt();
		
		System.out.println("Enter your roll");
		int roll = scn.nextInt();
		
		scn.nextLine(); 
		
		System.out.println("Enter your name: ");
		String name = scn.nextLine();
		
		System.out.println("Name" + name + "Age " +age + "Roll " + roll);
				

	}

}
