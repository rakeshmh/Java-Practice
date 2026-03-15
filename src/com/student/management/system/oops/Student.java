package com.student.management.system.oops;

import com.student.management.system.oops.Student.StudentBuilder;

public abstract class Student extends Person {
	// Instance variables - declared inside class and non-static

	private final int roll_number;
	private final double marksObtainedInEnglish;
	private final double marksObtainedInMaths;
	private final double marksObtainedInScinence;
	protected final double totalMarks;
	protected String grade;
	protected double percentage;
	private static int studentCount = 0;

	protected Student(StudentBuilder studentBuilder) {
		super(studentBuilder.name, studentBuilder.age, studentBuilder.contactnumber, studentBuilder.address);
		this.roll_number = studentBuilder.roll_number;
		this.marksObtainedInEnglish = studentBuilder.marksObtainedInEnglish;
		this.marksObtainedInMaths = studentBuilder.marksObtainedInMaths;
		this.marksObtainedInScinence = studentBuilder.marksObtainedInScience;
		totalMarks = calculateTotalMarks();

		studentCount++;

	}

	public int getRoll_number() {
		return roll_number;
	}

	public double getMarksObtainedInEnglish() {
		return marksObtainedInEnglish;
	}

	public double getMarksObtainedInMaths() {
		return marksObtainedInMaths;
	}

	public double getMarksObtainedInScinence() {
		return marksObtainedInScinence;
	}

	public double getTotalmarks() {
		return totalMarks;
	}

	public double getPercentage() {
		return percentage;
	}

	@Override
	public String toString() {
		return "Student [name=" + name + ", age=" + age + ", roll_number=" + roll_number + ", marksObtainedInEnglish="
				+ marksObtainedInEnglish + ", marksObtainedInMaths=" + marksObtainedInMaths
				+ ", marksObtainedInScinence=" + marksObtainedInScinence + ", totalMarks=" + totalMarks + ", grade="
				+ grade + ", percentage=" + percentage + ", contactnumber=" + contactnumber + ", address=" + address
				+ "]";
	}

	public final double calculateTotalMarks() {
		// total_marks is local variable defined inside the method
		double totalmarks = marksObtainedInEnglish + marksObtainedInMaths + marksObtainedInScinence;
		return totalmarks;
	}

	public abstract double calculatepercentage();

	public final String calculateGrade() {
		String grade;
		if (percentage == 0) {
			grade = "Cannot be calculated";
		} else {
			grade = GradePolicy.calculateGrade(percentage);
		}
		return grade;
	}

	public void displayStudentInfo() {
		System.out.println("Student Informcation");
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Contact Number : " + contactnumber);
		System.out.println("Address : " + address);
		System.out.println("Roll number : " + roll_number);
		System.out.println("Maths marks : " + marksObtainedInMaths);
		System.out.println("Science marks : " + marksObtainedInScinence);
		System.out.println("English marks : " + marksObtainedInEnglish);
		System.out.println("================================");
		System.out.println("Total Marks : " + totalMarks);
		System.out.println("Percentage : " + percentage);
		System.out.println("Grade : " + grade);
		System.out.println("================================");
		System.out.println("");

	}

	public boolean updateInformation(String newAddress, String newContactNumber) {

		System.out.println("Requesting parent approval");
		boolean parentApprovalStatus = parentApproval();

		if (parentApprovalStatus) {
			if (super.updateInformation(newAddress, newContactNumber)) {
				System.out.println("Notifying the parent");
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	public boolean updateInformation(String newAddress) {

		System.out.println("Requesting parent approval");
		boolean parentApprovalStatus = parentApproval();

		if (parentApprovalStatus) {
			if (super.updateInformation(newAddress)) {
				System.out.println("Notifying the parent");
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	public boolean updateInformation(String newContactNumber, boolean update) {

		System.out.println("Requesting parent approval");
		boolean parentApprovalStatus = parentApproval();

		if (parentApprovalStatus) {
			if (super.updateInformation(newContactNumber, update)) {
				System.out.println("Notifying the parent");
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	private boolean parentApproval() {
		return true;
	}

	public static int getTotalStudents() {
		return studentCount;
	}

	public abstract static class StudentBuilder {
		// Mandatory
		private String name;
		private int age;
		private String contactnumber;
		private String address;

		// Optional
		private int roll_number;
		private double marksObtainedInEnglish;
		private double marksObtainedInMaths;
		private double marksObtainedInScience;
		private double totalmarks;

		public StudentBuilder(String name, int age, String contactnumber, String address) {

			if (validateage(age) && validateContactnumber(contactnumber) && validateAddress(address)) {

				this.name = name;
				this.age = age;
				this.contactnumber = contactnumber;
				this.address = address;
			}
		}

		public StudentBuilder withmarksObtainedInEnglish(int marksObtainedInEnglish) {
			this.marksObtainedInEnglish = marksObtainedInEnglish;
			return this;
		}

		public StudentBuilder withmarksObtainedInMaths(int marksObtainedInMaths) {
			this.marksObtainedInMaths = marksObtainedInMaths;
			return this;
		}

		public StudentBuilder withmarksObtainedInScience(int marksObtainedInScience) {
			this.marksObtainedInScience = marksObtainedInScience;
			return this;
		}

		public StudentBuilder withRollNumber(int roll_number) {
			this.roll_number = roll_number;
			return this;
		}

		public abstract Student build();

		public boolean validateage(int age) {
			if (age < 21 & age >= 10) {
				return true;
			} else {
				System.err.println("Invalid age");
				return false;
			}

		}

		private boolean validateContactnumber(String contactnumber) {
			if (contactnumber.matches("\\d{10}")) {
				return true;
			} else {
				System.err.println("Invalid Contact Number");
				return false;
			}

		}

		private boolean validateAddress(String address) {
			if (address.isEmpty() || address == null) {
				System.err.println("Invalid address");
				return false;
			} else {
				return true;
			}
		}

		public boolean validaterollnumber(int rollnumber) {
			if (rollnumber >= 1 && rollnumber < 100) {
				System.err.println("Invalid roll number");
				return false;
			} else {

				return true;
			}
		}

		public boolean validatemarks(double marksforthesubject) {
			if (marksforthesubject > 100 || marksforthesubject < 0) {
				System.err.println("Invalid marks");
				return false;
			} else {
				return true;
			}

		}

	}
}