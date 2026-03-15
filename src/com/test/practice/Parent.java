package com.test.practice;

public class Parent {

	protected String name;
	protected String address;
	protected String contactNumber;

	public Parent(String name, String address, String contactNumber) {
		if (validateAddress(address) && validateContactNumber(contactNumber)) {
		this.name = name;
		this.address = address;
		this.contactNumber = contactNumber;
	}}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getAddress() {
		return address;
	}

	public void setAddress(String address) {
		if (validateAddress(address)) {
			this.address = address;
		}
	}

	public String getContactNumber() {
		return contactNumber;
	}

	public void setContactNumber(String contactNumber) {
		if (validateContactNumber(contactNumber)) {
			this.contactNumber = contactNumber;
		}
	}

	public boolean validateAddress(String address) {
		if (address.isEmpty() || address == null) {
			System.err.println("Invalid address");
			return false;
		} else {
			return true;
		}
	}

	public boolean validateContactNumber(String contactNumber) {
		if (contactNumber.matches("\\d{10}")) {
			return true;
		} else {
			System.err.println("Invalid contact number");
			return false;
		}
	}
	
	public boolean updateInformation(String newAddress, String newContactNumber) {
		if(validateAddress(newAddress) && validateContactNumber(newContactNumber)) {
			this.address = newAddress;
			this.contactNumber = newContactNumber;
			System.out.println("Updated the contact details");
			return true;
		}
		else {
			return false;
		}
	}

}
