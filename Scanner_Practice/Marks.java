package com.ssg;

import java.util.Scanner;

public class Marks {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("ENTER YOUR MARK :");
		double Marks = sc.nextDouble();
		System.out.println("TOtal Marks :");
		double TotalM = sc.nextDouble();

		double Percentage = (Marks / TotalM) * 100;

		System.out.println("Percentage =" + Percentage);

		sc.close();
	}
}
