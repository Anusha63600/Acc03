package com.tnsif.constructorprogram;

class Student1{
	int id;
	String name;
	
Student1(int id,String name){
	this.id=id;
	this.name=name;
}
void display() {
	System.out.println("id "+id);
	System.out.println("name "+name);
}
}

public class Parameter {
	public static void main(String[] args) {
		Student1 t1=new Student1(100,"anusha");
		Student1 t2=new Student1(200,"amma");
		t1.display();
		t2.display();
}

}
