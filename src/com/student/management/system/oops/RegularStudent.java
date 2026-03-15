package com.student.management.system.oops;

public final class RegularStudent extends Student{

	protected RegularStudent(StudentBuilder studentBuilder) {
		super(studentBuilder);
		percentage = calculatepercentage();
		grade = calculateGrade();
		
	}

	@Override
	public double calculatepercentage() {
		double percentage = totalMarks/3;
		return percentage;
	}

	
	public static class RegularStudentBuilder extends StudentBuilder{

		public RegularStudentBuilder(String name, int age, String contactnumber, String address) {
			super(name, age, contactnumber, address);
			
		}

		@Override
		public Student build() {
			Student s1 = new RegularStudent(this);
			return s1;
		}
		
	}
}
