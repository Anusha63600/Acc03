package com.tnsif.polymorphism;

class Calculator{
	void add(int a,int b) {
		System.out.println("sum= "+(a+b));
	}
	void add(int a,int b,int c) {
		System.out.println("sum="+(a+b+c));
	}
	void add(double a,double b) {
		System.out.println("sum="+(a+b));
	}
}
public class Methodoverloading {
	public static void main(String[] args) {
		Calculator c=new Calculator();
		c.add(2, 3);
		c.add(5.6,4.8);
		c.add(2, 3,4);
	}

}
