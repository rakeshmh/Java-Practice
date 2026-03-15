package com.string.demo;

public class StringDemo {

	public static void main(String[] args) {
		
		String x = "Rakesh";
		String y = "rakesh";
		
		System.out.println(x==y);
		System.out.println(x.equals(y));
		System.out.println(x.equalsIgnoreCase(y));
		
		System.out.println(x.toLowerCase());
		System.out.println(x.toUpperCase());
		
		System.out.println(x.concat(" Huddar"));
		
		System.out.println(x.charAt(1));
		
		System.out.println(y.isEmpty());
		
		System.out.println(y.contains("r"));
		System.out.println(y.substring(2, 4));
		System.out.println(y.indexOf("s"));
		System.out.println(y.replace("r","R"));
		//System.out.println(y.contains("r"));
		
		
		
		
	}

}
