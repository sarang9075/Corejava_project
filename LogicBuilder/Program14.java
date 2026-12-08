package com.jbk;

public class Program14 {
	public static void main(String[] args) {
		String str = "programming";

		for (int i = 0; i < str.length(); i++) {
			char ch = str.charAt(i);

			if (str.indexOf(ch) != str.lastIndexOf(ch)) {
				if (str.indexOf(ch) == i)
					System.out.println(ch);
			}
		}
	}
}
