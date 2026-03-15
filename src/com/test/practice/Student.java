package com.test.practice;

public class Student extends Parent {

	private int age;
	private int rollnumber;
	private double markScince;
	private double markMaths;
	private double markEnglish;
	private double totalMarks;
	private double percentage;
	private String grade;

	public Student(String name, String address, String contactNumber, int age, int rollnumber, double markScince,
			double markMaths, double markEnglish) {
		super(name, address, contactNumber);
		this.age = age;
		this.rollnumber = rollnumber;
		this.markScince = markScince;
		this.markMaths = markMaths;
		this.markEnglish = markEnglish;
		calculateTotalMarks();
		calulatePercentage();

	}

	public void calculateTotalMarks() {
		totalMarks = markScince + markMaths + markEnglish;
	}

	public void calulatePercentage() {
		percentage = totalMarks / 3;
	}

	public boolean updateInformation(String newAddress, String newContactNumber) {

		System.out.println("Requesting parent approval");
		boolean parentApproval = parantApproval();

		if (parentApproval) {
			if (super.updateInformation(newAddress, newContactNumber)) {
				System.out.println("Notifying the parents");
				return true;
			}

		} else {
			System.err.println("No approval from the parent");
			return false;
		}
		return false;
	}

	private boolean parantApproval() {
		// TODO Auto-generated method stub
		return true;
	}
	
	public void displayStudentInformation() {
		System.out.println("Name : " +name);
		System.out.println("Address : " +address);
		System.out.println("Contact Number : " +contactNumber);
		System.out.println("total Marks : " + totalMarks);
		System.out.println("Percentage : " +percentage);
	}

}
