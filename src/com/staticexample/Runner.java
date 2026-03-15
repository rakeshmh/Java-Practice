package com.staticexample;

public class Runner {

	public static void main(String[] args) {
		
		System.out.println(Emp.companyName);
		Emp e1 = new Emp("Rakesh");
		Emp e2 = new Emp("Prisha");
		Emp e3 = new Emp("Rockey");
		Emp e4 = new Emp("Rah");
		System.out.println(e1.companyName);
		System.out.println(Emp.companyName);

	}

}
