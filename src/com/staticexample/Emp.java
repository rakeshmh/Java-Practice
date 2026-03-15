package com.staticexample;

public class Emp {

	private String name;
	public static String companyName;

	static {
		companyName = "Infosys";
		System.out.println("Inside Static Block 1 ");
	}

	static {
		System.out.println("Inside Static Block 2");
	}

	static {
		System.out.println("Inside Static Block 3");
	}

	public Emp(String name) {
		super();
		this.name = name;
		this.companyName = "Accenture";
		System.out.println("Inside Constructor");
	}

}
