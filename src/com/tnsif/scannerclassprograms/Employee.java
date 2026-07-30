package com.tnsif.scannerclassprograms;

import java.util.Scanner;

public class Employee {
	int empId;
	String empname;
	double salary;
	
	void display() {
		System.out.println("employee id:"+ empId);
		System.out.println("employee name:"+ empname);
		System.out.println("employee salary"+ salary);
	}
	public static void main(String[] args) {
		Scanner sc=new Scanner(System.in);
		Employee e=new Employee();
		
		System.out.println("enter the id");
		e.empId=sc.nextInt();
		sc.nextLine();
		
		System.out.println("enter the name");
		e.empname=sc.next();
		
		System.out.println("enter the salary");
		e.salary=sc.nextInt();
	}


}
