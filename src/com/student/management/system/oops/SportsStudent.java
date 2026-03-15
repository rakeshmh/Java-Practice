package com.student.management.system.oops;

public class SportsStudent extends Student {

	private double sportsScore;


	private SportsStudent(StudentBuilder studentBuilder) {
		super(studentBuilder);

		this.sportsScore = ((SportsStudentBuilder) studentBuilder).sportsScore;
		percentage = calculatepercentage();
		grade = calculateGrade();
	}

	@Override
	public double calculatepercentage() {
		
		System.out.println("Total Marks :" +totalMarks) ;
		System.out.println("Sports Mark :" + sportsScore);

		double academincPercentage = getTotalmarks() / 3;
		double finalPrecentage = (academincPercentage * 0.8 + sportsScore * 0.2);

		return finalPrecentage;
	}

	public static class SportsStudentBuilder extends StudentBuilder {

		private double sportsScore;

		public SportsStudentBuilder(String name, int age, String contactnumber, String address) {
			super(name, age, contactnumber, address);
			// TODO Auto-generated constructor stub

		}

		public SportsStudentBuilder withSportsScore(double sportsScore) {
			if (sportsScore >= 0 && sportsScore <= 100) {
				this.sportsScore = sportsScore;
			}
			return this;
		}

		@Override
		public Student build() {
			Student S1 = new SportsStudent(this);
			return S1;
		}

	}
}
