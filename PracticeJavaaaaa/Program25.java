package com.ok;

public class Program25 {
	public static void main(String[] args) {
		int arr[] = { 10, 50, 30, 40, 20 };

		int largest = Integer.MIN_VALUE;
		int second = Integer.MIN_VALUE;

		for (int n : arr) {
			if (n > largest) {
				second = largest;
				largest = n;
			} else if (n > second && n != largest) {
				second = n;
			}
		}

		System.out.println("Second Largest = " + second);
	}
}
