package com.tka;

public class Multiple_Topic {
	public static void main(String[] args) {
		// Variable & data type
		int num = 120;
		int a = 10;
		int b = 20;
		// Addition
		num = a + b;
		System.out.println("Num =" + num);

		// Even or Odd
		if (num % 2 == 0) {
			System.out.println("NUM is even");
		} else {
			System.out.println("Num is odd");
		}

		// positive and negetive
		if (num > 0) {
			System.out.println(num + "Num is positive number");
		} else {
			System.out.println(num + "Num is Negetive number");

		}
		// 5. Reverse Number
		int original = num;
		int reverse = 0;

		while (num != 0) {
			int digit = num % 10;
			reverse = reverse * 10 + digit;
			num = num / 10;
		}

		System.out.println("Reverse = " + reverse);

		// 6. Palindrome
		if (original == reverse) {
			System.out.println("Palindrome");
		} else {
			System.out.println("Not Palindrome");
		}

		// 7. Factorial
		int n = 5;
		int factorial = 1;

		for (int i = 1; i <= n; i++) {
			factorial = factorial * i;
		}

		System.out.println("Factorial = " + factorial);

		// 8. Prime Number
		int number = 13;
		boolean prime = true;

		for (int i = 2; i < number; i++) {
			if (number % i == 0) {
				prime = false;
				break;
			}
		}

		if (prime) {
			System.out.println(number + " is Prime");
		} else {
			System.out.println(number + " is Not Prime");
		}
	}
}
