package com.student.management.system.oops;

public final class Teacher extends Person {

	private String empID;
	private String subject;
	private int yoe;
	private double salary;
	private static int teacherCount = 0;

	public Teacher(String name, int age, String contactnumber, String address, String empID, String subject, int yoe) {
		super(name, age, contactnumber, address);
		this.empID = empID;
		this.subject = subject;
		this.yoe = yoe;
		calculatesalary();
		teacherCount++;
	}

	public String getEmpID() {
		return empID;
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

	protected final void calculatesalary() {
		salary = 30000 + (yoe * 5000);
	}

	@Override
	public String toString() {
		return "Teacher [empID=" + empID + ", subject=" + subject + ", yoe=" + yoe + ", salary=" + salary + ", name="
				+ name + ", age=" + age + ", contactnumber=" + contactnumber + ", address=" + address + "]";
	}

	public void displayteacherInfo() {
		System.out.println("Name : " + name);
		System.out.println("Age : " + age);
		System.out.println("Contact Number : " + contactnumber);
		System.out.println("Adress : " + address);
		System.out.println("Emp ID : " + empID);
		System.out.println("Subject : " + subject);
		System.out.println("Experience : " + yoe);
		System.out.println("Salary : " + "$" + salary);
		System.out.println("==========================");
	}

	public boolean updateInformation(String newAddress, String newContactNumber) {

		System.out.println("Requesting HR approval");
		boolean hrApproval = hrApproval();

		if (hrApproval) {
			if (super.updateInformation(newAddress, newContactNumber)) {
				System.out.println("Notifying the HR");
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	public boolean updateInformation(String newAddress) {

		System.out.println("Requesting HR approval");
		boolean hrApproval = hrApproval();

		if (hrApproval) {
			if (super.updateInformation(newAddress)) {
				System.out.println("Notifying the HR");
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	public boolean updateInformation(String newContactNumber, boolean update) {

		System.out.println("Requesting HR approval");
		boolean hrApproval = hrApproval();

		if (hrApproval) {
			if (super.updateInformation(newContactNumber, update)) {
				System.out.println("Notifying the HR");
				return true;
			} else {
				return false;
			}
		}
		return false;
	}

	private boolean hrApproval() {
		// TODO Auto-generated method stub
		System.out.println("HR approoved");
		return true;
	}

	public static int getTotalTeacher() {
		return teacherCount;
	}

}
