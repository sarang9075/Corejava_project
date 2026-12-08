package com.jbk;
package com.jbk;
class Student1 {
	private int age;

	public void setAge(int a) {
		age = a;
	}

	public int getAge() {
		return age;
	}

	public static void main(String[] args) {
		Student s = new Student();

		s.setAge(22);
		System.out.println(s.getAge());
	}
}
