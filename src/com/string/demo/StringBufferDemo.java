package com.string.demo;

public class StringBufferDemo {

	public static void main(String[] args) {
		StringBuffer sb= new StringBuffer ("Hello Rakesh");
		
		System.out.println(sb.charAt(4));
		//System.out.println(sb.append("Test"));
		System.out.println(sb.length());
		System.out.println(sb.isEmpty());
		//System.out.println(sb.reverse());
		System.out.println(sb);
		
		System.out.println(sb.delete(2, 4));
		System.out.println(sb.capacity());
		
		

	}

}
