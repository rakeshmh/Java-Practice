package test;

import java.util.Scanner;

public class BasicCalculator {

	public static void main(String[] args) {
		// TODO Auto-generated method stub
		Scanner sc = new Scanner(System.in);
		System.out.println("Calculaotr :-");
		
		System.out.println("Enter the first number :");
		double i = sc.nextDouble();
		System.out.println("Enter the second number :");
		double j = sc.nextDouble();
		
		System.out.println("Enter the operation you want to perfomr :");
		String s = sc.next();
		
		if(s.equals("+"))
		{
			double add = i+j;
			System.out.println("The sum of the 2 numbers is :" + add);
		}
		else if (s.equals("-"))
		{
			double minus = i+j;
			System.out.println("The substraciton of the 2 numbers is :" +minus);
		}
		else if (s.equals("*"))
		{
			double mult = i+j;
			System.out.println("The multiplication of the 2 numbers is :"+mult);
		}
		else if (s.equals("/"))
		{
			double div = i+j;
			System.out.println("The division of the 2 numbers is :"+div);
		}
		sc.close();
	
	
	}
}
