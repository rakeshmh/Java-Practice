package com.student.management.system.oops;

public abstract class Person {

	protected String name;
	protected int age;
	protected String contactnumber;
	protected String address;
	private static int personCounter=0;

	public Person(String name, int age, String contactnumber, String address) {
		if (validateAddress(address) && validateContactnumber(contactnumber)) {
			this.name = name;
			this.age = age;
			this.contactnumber = contactnumber;
			this.address = address;
			personCounter++;
		}
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public int getAge() {
		return age;
	}

	public void setAge(int age) {
		this.age = age;
	}

	public String getContactnumber() {
		return contactnumber;
	}

	public void setContactnumber(String contactnumber) {
		if (validateContactnumber(contactnumber)) {
			this.contactnumber = contactnumber;
		}
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		if (validateAddress(address)) {
			this.address = address;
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

	protected boolean updateInformation(String newAddress, String newContactnumber) {
		if (validateAddress(newAddress) && validateContactnumber(newContactnumber)) {
			this.address = newAddress;
			this.contactnumber = newContactnumber;
			System.out.println("Updated Contact Information");
			return true;
		} else {
			return false;
		}
	}

	protected boolean updateInformation(String newAddress) {
		if (validateAddress(newAddress)) {
			this.address = newAddress;
			System.out.println("Updated address Information");
			return true;
		} else {
			return false;
		}
	}

	protected boolean updateInformation(String newContactNumber, boolean update) {
		if (validateAddress(newContactNumber)) {
			this.address = newContactNumber;
			System.out.println("Updated contact Information");
			return true;
		} else {
			return false;
		}

	}
	
	public static int getPersonCount() {
		return personCounter;
	}

}
