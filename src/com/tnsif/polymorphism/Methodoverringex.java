package com.tnsif.polymorphism;

class Rectangle1{
	
	void calculate() {
		System.out.println("rectangle");
	
	}
	void calculate(int a,int b) {
		System.out.println("rectangle:"+(a*b));
	}
}
public class Methodoverringex {
public static void main(String[] args) {
	Rectangle1 r=new Rectangle1();
	r.calculate();
	r.calculate(5,5);
	
}
}
