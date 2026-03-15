package com.cal;

public class MethodOverload {

	public static void main(String[] args) {
		int a = 10;
		double b = 20;
		int c = 30;
		
		addNumber(a, c);
		addNumber(a,b,c);
		addNumber(b,a,c);

	}

	private static void addNumber(int a, double b, int c) {
		System.out.println(a+b+c);
	}

	private static void addNumber(int a, int c) {
		System.out.println(a+c);
	}
	
	private static void addNumber(double a, int b, int c) {
		System.out.println(a+b+c);
	}

}
