package com.tka;

public class LargestThree {
	public static void main(String[] args) {
		int A = 10;
		int B = 20;
		int C = 30;
		if (A >= B && A >= C) {
			System.out.println(A);
		} else if (B >= A && B >= C) {
			System.out.println(B);

		} else {
			System.out.println(C);
		}
	}
}
