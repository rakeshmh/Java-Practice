package com.javaarray;

public class TestArray {

	public static void main(String[] args) {
		
		int marks [] = new int [5];
		marks [0] = 1;
		marks [1] = 3;
		marks [2] = 4;
		marks [3] = 5;
		marks [4] = 6;
		
		for (int i=0;i<5;i++) {
			System.out.println(marks[i]);
			}
		
		for (int j =0;j<marks.length;j++) {
			System.out.println(marks[j]);
		}
	}

}
