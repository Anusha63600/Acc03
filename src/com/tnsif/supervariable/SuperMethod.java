package com.tnsif.supervariable;
class Company{
	void work() {
		System.out.println("employee is working");
	}
}
class Coworkingspace extends Company{
	void work() {
		System.out.println("Training is traching java");
	}
	void display() {
		super.work();
		work();
	}
}
public class SuperMethod {
	public static void main(String[] args) {
		Coworkingspace c=new Coworkingspace();
		c.display();
		
	}

}
