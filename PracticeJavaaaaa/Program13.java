package com.ok;

public class Program13 {
	public static void main(String[] args) {
		int n = 1234, sum = 0;
		while (n > 0) {
			sum = sum + n % 10;
			n = n / 10;
		}
		System.out.println(sum);
	}
}
