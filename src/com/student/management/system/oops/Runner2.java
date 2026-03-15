package com.student.management.system.oops;

public class Runner2 {

	public static void main(String[] args) {

		Student s1 = new Student.StudentBuilder("Rakesh", 15, "1234567890", "BTM").withRollNumber(22)
				.withmarksObtainedInEnglish(96).withmarksObtainedInMaths(90).withmarksObtainedInScience(87).build();

		System.out.println(s1);
		s1.displayStudentInfo();

	}

}
