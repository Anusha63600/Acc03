package com.tnsif.constructorprogram;

class Student{
	int id;
	String Name;
	
	Student(){
		id=10;
		Name="anusha";
	}
	void display() {
		System.out.println("id "+id);
		System.out.println("name "+Name);
		
	}

}

public class StudentMain {

	public static void main(String[] args) {
		
		Student s=new Student();
		s.display();
	}

}
