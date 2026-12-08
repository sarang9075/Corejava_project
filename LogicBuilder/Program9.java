package com.jbk;

public class Program9 {
	public static void main(String[] args) {
		int arr[] = { 10, 20, 10, 30, 10, 40 };
		int target = 10, count = 0;

		for (int n : arr) {
			if (n == target)
				count++;
		}

		System.out.println("Frequency = " + count);
	}
}
