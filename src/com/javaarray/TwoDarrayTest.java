package com.javaarray;

public class TwoDarrayTest {

	public static void main(String[] args) {
		
		int a[][] = new int[4][2];
		
		for (int row_index = 0; row_index< a.length; row_index ++) {
			
			for(int col_index = 0; col_index< a[0].length; col_index++) {
				
				System.out.print(a[row_index][col_index] +" ");			
			}
			System.out.println("");
		}
	}
}
