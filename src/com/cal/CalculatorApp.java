package com.cal;

public class CalculatorApp {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		double n1 = 10;
		int n2 = 5;
		
		double result1 = calculateSum(n1,n2);
		System.out.println("Sum =" + result1);
		
		double result2 = calculateSubstraction(n1, n2);
		System.out.println("Diff =" + result2);
		
		double result3 = calculateMul(n1, n2);
		System.out.println("Multiplication =" + result3);
	}

	public static double calculateSubstraction(double n1, int n2) {
		double result;
		result = n1-n2;
		return result;
	}
	
	public static double calculateSum(double n1,int n2) {
		double result = n1+n2;
		return result;
	}

	public static double calculateMul(double n1,int n2) {
		double result = n1*n2;
		return result;
	}
}
