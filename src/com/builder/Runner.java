package com.builder;

public class Runner {

	public static void main(String[] args) {
		
		Employee e = new Employee("Rakesh", 10, 12000);
		
		Employee e2 = new Employee.Builder().name("Rakesh").empId(323).salary(34222).build();
		System.out.println(e2);

	}

}
