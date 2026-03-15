package com.student.management.system.oops;

public class Runner3 {

	public static void main(String[] args) {
		
		Student s3 = new RegularStudent.RegularStudentBuilder("Rakesh", 19, "9898998989", "Pune")
				.withRollNumber(2)
				.withmarksObtainedInEnglish(77)
				.withmarksObtainedInMaths(88)
				.withmarksObtainedInScience(98)
				.build();
		System.out.println(s3);

		
		Student s2 = new SportsStudent.SportsStudentBuilder("RAk", 14, "9899898989", "pune")
				.withSportsScore(76)
				.withmarksObtainedInEnglish(76)
				.withmarksObtainedInMaths(88)
				.withmarksObtainedInScience(83)
				.withRollNumber(5)
				.build();
		System.out.println(s2);
	}

}
