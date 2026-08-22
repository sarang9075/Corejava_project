package com.tka;

import java.util.ArrayList;

public class ComplateArrayPractice {
	public static void main(String[] args) {

		ArrayList<Integer> numbers = new ArrayList<>();
		numbers.add(10);
		numbers.add(20);
		numbers.add(30);
		numbers.add(40);
		numbers.add(50);
		numbers.add(60);
		System.out.println("Orignal List" + numbers);

		// Get
		System.out.println("Value at index 2:" + numbers.get(2));

		// Update
		numbers.set(2, 100);
		System.out.println("After Update :" + numbers);

		// Remove
		numbers.remove(0);
		System.out.println("After Remove:" + numbers);

//		contains
		System.out.println("Contains 50:" + numbers.contains(50));

		// size
		System.out.println("Size:" + numbers.size());

		// For each
		System.out.println("Element");
		for (int num : numbers) {
			System.out.println(num);
		}
	}
}
