package com.tnsif.supervariable;

import com.tnsif.encapsulation.Main;

class Employee{
	String Name="anusha";
}
class Trainer extends Employee{
	String Name="savitha";

void display() {
	System.out.println("Name :"+Name);
	System.out.println("Name :"+super.Name);
}
}

public class Supervariable {
	public static void main(String[] args) {
		Trainer t=new Trainer();
		t.display();
	}

}
