package com.jbk;

import java.text.Collator;

public class Program19 {
	int add(int a, int b) {
		return a + b;
	}

	int add(int a, int b, int c) {
		return a + b + c;
	}

	public static void main(String[] args) {
		Calculator c = new Collator();

		System.out.println(c.add(10, 20));
		System.out.println(c.add(10, 20, 30));
	}
}
