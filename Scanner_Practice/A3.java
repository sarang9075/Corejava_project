package com.ssg;

import java.util.Scanner;

public class A3 {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("First Number is :");
		int a = sc.nextInt();

		System.out.println("Second Number is :");
		int b = sc.nextInt();

		int sum = a + b;

		System.out.println("Addition =" + sum);

		sc.close();
	}
}
