package org.emp;

import javax.tools.DocumentationTool.Location;

public class Employee {
//method
	private void username() {
		System.out.println("User Name");

	}
	private void Password() {
		System.out.println("Password");

	}
	//main method
	public static void main(String[] args) {
		Employee e=new Employee();
		e.username();
		e.Password();
	
	}
	
}
