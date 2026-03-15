package com.builder;

public class Run {

	public static void main(String[] args) {
			Emp e1 = new Emp("rakesh", 322, 58759);
			System.out.println(e1);
			
			Emp e2 = new Emp.Builder().Name("Rakesh").EmpID(345).Salary(456456).build();
			System.out.println(e2);
	}

}
