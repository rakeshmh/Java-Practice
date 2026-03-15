package com.tostring.method;

public class Runner {

	public static void main(String[] args) {
		
		Student s1 = new Student("Test",12,33,88,75,88,"B");

		System.out.println(s1);
		
		Student s2 = new Student ("Rakesh",133,54,77,78,79,"A");
		System.out.println(s2);
		
		Student s3 = new Student ("Rakesh",133,54,77,78,79,"A");
		System.out.println(s3);
		
		System.out.println(s2.equals(s3));
	}

}
