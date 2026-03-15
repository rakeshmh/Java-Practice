package com.student.management.system.oops;

public class Runner {

	public static void main(String[] args) {

		Person s1 = new Student("Rakesh", 22, "9035398693", "BTM", 34, 88.9, 88.6, 98.5);
		//Object is going to be created of Child class and Reference type will be of parent class - Upcasting
		((Student)s1).calculateTotalMarks(); // Explicite type casting or Downcasting
		((Student)s1).calculatepercentage();
		((Student)s1).calculateGrade();
		((Student)s1).displayStudentInfo();
		
		
		//Person s2 = new Student("RK", 23, "9035398693", "BTM", 34, 76, 66, 60);
		//Object is going to be created of Child class and Reference type will be of parent class - Upcasting
		((Student)s2).calculateTotalMarks(); // Explicite type casting or Downcasting
		((Student)s2).calculatepercentage();
		((Student)s2).calculateGrade();
		((Student)s2).displayStudentInfo();
		
	//	s1.updateInformation("Pune"); //Method overring will happen, Java identifies which method to call during run time [Run time polymorphism]
		//((Student)s1).displayStudentInfo();

		Person t1 = new Teacher("Teacher1", 45, "8998947788", "Bangalore", "T345", "Science", 1);
		((Teacher)t1).displayteacherInfo();
		//t1.updateInformation("0000000000");
	//	((Teacher)t1).displayteacherInfo();
		
		System.out.println("Total people joined today "+ Person.getPersonCount());
		System.out.println("Total students joined today" + Student.getTotalStudents());
		System.out.println("Total teachers joined today" + Teacher.getTotalTeacher());
		
	}

}
