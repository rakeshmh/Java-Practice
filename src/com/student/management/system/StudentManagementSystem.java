package com.student.management.system;

import java.util.Scanner;

public class StudentManagementSystem {

	public static String studentName[] = new String[100];
	public static int studentAge[] = new int[100];
	public static double marksObtainedInEnglish[] = new double[100];
	public static double marksObtainedInMaths[] = new double[100];
	public static double marksObtainedInScience[] = new double[100];
	public static String studentGrade[] = new String[100];
	public static int studentRollNo[] = new int[100];
	public static Scanner scanner = new Scanner(System.in);
	public static int index;

	public static void main(String[] args) {

		System.out.println("Student Management System");

		int option;
		System.out.println("Press 1 to - Add Student Information");
		System.out.println("Press 2 to - Print Student Information");
		System.out.println("Press 3 to - Print All Student Information");
		System.out.println("Press 4 to - Exit");

		while (true) {

			System.out.println("Enter the option between 1-4");
			option = scanner.nextInt();

			switch (option) {
			case 1:
				addStudentDetails();
				break;
			case 2:
				printStudentInfo();
				break;
			case 3:
				printAllStudentInfo();
				break;
			case 4:
				exitApp();
				break;
			}
		}
	}

	public static void addStudentDetails() {

		System.out.println("Enter the name of the student");
		studentName[index] = scanner.next();

		System.out.println("Enter the age of the student");
		studentAge[index] = scanner.nextInt();

		System.out.println("Enter the name of the student roll number");
		studentRollNo[index] = scanner.nextInt();

		System.out.println("Enter the marks for English");
		marksObtainedInEnglish[index] = scanner.nextDouble();

		System.out.println("Enter the marks for Maths");
		marksObtainedInMaths[index] = scanner.nextDouble();

		System.out.println("Enter the marks for Science");
		marksObtainedInScience[index] = scanner.nextDouble();

		double totalMarksObtained = marksObtainedInEnglish[index] + marksObtainedInMaths[index]
				+ marksObtainedInScience[index];
		double percentageObtained = totalMarksObtained / 3;

		if (percentageObtained <= 90) {
			studentGrade[index] = "A";
		} else if (percentageObtained <= 80 && percentageObtained > 90) {
			studentGrade[index] = "B";
		} else if (percentageObtained > 80) {
			studentGrade[index] = "C";
		}

		index = index + 1;

		System.out.println("Student detail added successfully");
	}

	public static void printStudentInfo() {

		System.out.println("Enter the index");
		int userIndex = scanner.nextInt();

		System.out.println("Name : " + studentName[userIndex]);
		System.out.println("Age : " + studentAge[userIndex]);
		System.out.println("Roll Number : " + studentRollNo[userIndex]);
		System.out.println("English : " + marksObtainedInEnglish[userIndex]);
		System.out.println("Maths : " + marksObtainedInMaths[userIndex]);
		System.out.println("Science : " + marksObtainedInScience[userIndex]);
		System.out.println("Grade : " + studentGrade[userIndex]);
	}

	public static void printAllStudentInfo() {

		for (int i = 0; i < index; i++) {

			System.out.println("Name : " + studentName[i]);
			System.out.println("Age : " + studentAge[i]);
			System.out.println("Roll Number : " + studentRollNo[i]);
			System.out.println("English : " + marksObtainedInEnglish[i]);
			System.out.println("Maths : " + marksObtainedInMaths[i]);
			System.out.println("Science : " + marksObtainedInScience[i]);
			System.out.println("Grade : " + studentGrade[i]);
			System.out.println("=============================================================================================");
		}

	}

	public static void exitApp() {
		System.out.println("Exiting the applicaiton.");
		System.exit(0);

	}
}
