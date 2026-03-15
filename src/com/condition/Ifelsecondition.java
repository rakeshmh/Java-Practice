package com.condition;

public class Ifelsecondition {

	public static void main(String[] args) {
		int per = 89;
		char grade;
		
		if(per>=90) {
			grade = 'A';
		}
		else if(per >= 80 && per <90)
		{
			grade = 'B';
		}
		else if(per >=70 && per <80)
		{
			grade = 'C';
		}
		else {
			grade = 'D';
		}
		System.out.println(grade);
	}

}
