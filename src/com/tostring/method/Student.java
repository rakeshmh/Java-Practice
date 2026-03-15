package com.tostring.method;

import java.util.Objects;

public class Student {
	// Instance variables - declared inside class and non-static
		private String name;
		private int age;
		private int roll_number;
		private double marksObtainedInEnglish;
		private double marksObtainedInMaths;
		private double marksObtainedInScinence;
		private String grade;
		
		public Student() {
			System.out.println("Default Constructor");
		}

		public Student(String name, int age, int roll_number, double marksObtainedInEnglish,
				double marksObtainedInMaths, double marksObtainedInScinence, String grade) {
			super();
			this.name = name;
			this.age = age;
			this.roll_number = roll_number;
			this.marksObtainedInEnglish = marksObtainedInEnglish;
			this.marksObtainedInMaths = marksObtainedInMaths;
			this.marksObtainedInScinence = marksObtainedInScinence;
			this.grade = grade;
			
		}

		@Override
		public String toString() {
			return "Student [name=" + name + ", age=" + age + ", roll_number=" + roll_number
					+ ", marksObtainedInEnglish=" + marksObtainedInEnglish + ", marksObtainedInMaths="
					+ marksObtainedInMaths + ", marksObtainedInScinence=" + marksObtainedInScinence + ", grade=" + grade
					+ "]";
		}

		@Override
		public int hashCode() {
			return Objects.hash(age, grade, marksObtainedInEnglish, marksObtainedInMaths, marksObtainedInScinence, name,
					roll_number);
		}

		@Override
		public boolean equals(Object obj) {
			if (this == obj)
				return true;
			if (obj == null)
				return false;
			if (getClass() != obj.getClass())
				return false;
			Student other = (Student) obj;
			return age == other.age && Objects.equals(grade, other.grade)
					&& Double.doubleToLongBits(marksObtainedInEnglish) == Double
							.doubleToLongBits(other.marksObtainedInEnglish)
					&& Double.doubleToLongBits(marksObtainedInMaths) == Double
							.doubleToLongBits(other.marksObtainedInMaths)
					&& Double.doubleToLongBits(marksObtainedInScinence) == Double
							.doubleToLongBits(other.marksObtainedInScinence)
					&& Objects.equals(name, other.name) && roll_number == other.roll_number;
		}
		
		
		

}
