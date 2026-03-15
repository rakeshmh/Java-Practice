package com.emp.management.system;

public class Runner {

	public static void main(String[] args) {

		Teacher t1 = new Teacher("Teacher1", 45, "8989897788", "dfdfgdfg", "T345", "Science", 6);
		t1.displayteacherInfo();

		Teacher t2 = new Teacher("Teacher1", 45, "8989897788", "dfdfgdfg", "T745", "Science", 0);
		t2.displayteacherInfo();
	}

}
