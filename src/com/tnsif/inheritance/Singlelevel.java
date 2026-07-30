package com.tnsif.inheritance;

class Course{
	String coursename="java program";
	
	void showCourse() {
		System.out.println("course:" + coursename);
	}
}
	
class Student extends Course{
	String studentname="anusha";
	
	void showStudent() {
		System.out.println("student:" + studentname);
	}
}


public class Singlelevel {
	public static void main(String[] args) {
		Student s1=new Student();
		
		s1.showCourse();
		s1.showStudent();
	}

}
