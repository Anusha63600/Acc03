package com.tnsif.supervariable;


class Employee1{
	Employee1(){
		System.out.println("welcome to java");
	}
}
class Developer extends Employee1{
	Developer(){
		super();
		System.out.println("welcome to python");
	}
}
public class SuperConstructor {
public static void main(String[] args) {
	Developer d=new Developer();

}
}
