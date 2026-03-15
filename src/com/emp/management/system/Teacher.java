package com.emp.management.system;

public class Teacher {
	private String teacher_name;
	private int teacher_age;
	private String teacher_contactnumber;
	private String teacher_address;
	private String empID;
	private String subject;
	private int yoe;
	private double salary;
	
	private final double SALARY = 30000;
	private final double EXPERIENCEBONUS = 2000;
	
	public Teacher(String teacher_name, int teacher_age, String teacher_contactnumber, String teacher_address,
			String empID, String subject, int yoe) {
		if (validateage(teacher_age) && validatecontactnumber(teacher_contactnumber)
				&& validateaddress(teacher_address)&& validatempid(empID)) {
			this.teacher_name = teacher_name;
			this.teacher_age = teacher_age;
			this.teacher_contactnumber = teacher_contactnumber;
			this.teacher_address = teacher_address;
			this.empID = empID;
			this.subject = subject;
			this.yoe = yoe;
			calculatesalary();
		}
	}

	public boolean validateage(int age) {
		if (age > 21 && age <= 65) {
			return true;
		} else {
			System.err.println("Invalida age");
			return false;
		}
	}

	public boolean validatecontactnumber(String teacher_contactnumber) {
		if (teacher_contactnumber.matches("\\d{10}")) {
			return true;
		} else {
			System.err.println("Invalid contact number");
			return false;
		}
	}

	public boolean validateaddress(String address) {
		if (!address.isEmpty()) {
			return true;
		} else {
			System.err.println("Invalid address");
			return false;
		}
	}

	public boolean validatempid(String empid) {
		if (empid.matches("T\\d{3}")) {
			return true;
		} else {
			System.err.println("Invalid Emp ID");
			return false;
		}
	}

	public String getTeacher_name() {
		return teacher_name;
	}

	public void setTeacher_name(String teacher_name) {
		this.teacher_name = teacher_name;
	}

	public int getTeacher_age() {
		return teacher_age;
	}

	public void setTeacher_age(int teacher_age) {
		this.teacher_age = teacher_age;
	}

	public String getTeacher_contactnumber() {
		return teacher_contactnumber;
	}

	public void setTeacher_contactnumber(String teacher_contactnumber) {
		this.teacher_contactnumber = teacher_contactnumber;
	}

	public String getTeacher_address() {
		return teacher_address;
	}

	public void setTeacher_address(String teacher_address) {
		this.teacher_address = teacher_address;
	}

	public String getEmpID() {
		return empID;
	}

	public void setEmpID(String empID) {
		this.empID = empID;
	}

	public String getSubject() {
		return subject;
	}

	public void setSubject(String subject) {
		this.subject = subject;
	}

	public int getYoe() {
		return yoe;
	}

	public void setYoe(int yoe) {
		this.yoe = yoe;
	}

	private void calculatesalary() {
		salary = SALARY + (yoe * EXPERIENCEBONUS);

	}

	public void displayteacherInfo() {
		System.out.println("Teacher Information");
		System.out.println("Name : " + teacher_name);
		System.out.println("Age : " + teacher_age);
		System.out.println("Contact Number : " + teacher_contactnumber);
		System.out.println("Adress : " + teacher_address);
		System.out.println("Emp ID : " + empID);
		System.out.println("Subject : " + subject);
		System.out.println("Experience : " + yoe);
		System.out.println("Salary : " + "$" +salary);
		System.out.println("=====================");
	}

}
