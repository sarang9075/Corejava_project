package com.jbk;

public class Program6 {
	public static void main(String[] args) {
		int arr[] = { 20, 10, 5, 40, 30 };

		int first = Integer.MAX_VALUE;
		int second = Integer.MAX_VALUE;

		for (int n : arr) {
			if (n < first) {
				second = first;
				first = n;
			} else if (n < second && n != first) {
				second = n;
			}
		}

		System.out.println("Second Smallest = " + second);
	}
}
