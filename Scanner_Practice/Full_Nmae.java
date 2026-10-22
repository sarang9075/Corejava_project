package com.ssg;

import java.util.Scanner;

public class Full_Nmae {
	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		System.out.print("Enter age: ");
		int age = sc.nextInt();
		sc.nextLine(); // 

		System.out.print("Enter full name: ");
		String name = sc.nextLine();

		System.out.println("Name: " + name);
		System.out.println("Age: " + age);

		sc.close();
	}
}
